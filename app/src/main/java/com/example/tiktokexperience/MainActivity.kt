package com.example.tiktokexperience

import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.StaggeredGridLayoutManager
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout
import com.google.android.material.appbar.MaterialToolbar

class MainActivity : AppCompatActivity() {

    private var isSingleColumn = false   // 是否为单列模式

    private lateinit var swipeRefresh: SwipeRefreshLayout
    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: ExperienceAdapter

    private var currentPage = 1
    private var loading = false
    private val pageSize = 20

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val topAppBar: MaterialToolbar = findViewById(R.id.topAppBar)
        setSupportActionBar(topAppBar)

        swipeRefresh = findViewById(R.id.swipeRefreshLayout)
        recyclerView = findViewById(R.id.recyclerView)

        setupRecycler()
        setupRefresh()
        loadFirstPage()
    }

    /** 初始化 RecyclerView（默认双列瀑布流） */
    private fun setupRecycler() {
        recyclerView.layoutManager =
            StaggeredGridLayoutManager(2, StaggeredGridLayoutManager.VERTICAL)

        adapter = ExperienceAdapter(mutableListOf())
        recyclerView.adapter = adapter

        // 监听滑动实现上拉加载更多
        recyclerView.addOnScrollListener(object : RecyclerView.OnScrollListener() {
            override fun onScrolled(rv: RecyclerView, dx: Int, dy: Int) {
                super.onScrolled(rv, dx, dy)

                // dy > 0 表示向下滚动
                if (dy > 0 && !rv.canScrollVertically(1) && !loading) {
                    loadMore()
                }
            }
        })
    }

    /** 下拉刷新 */
    private fun setupRefresh() {
        swipeRefresh.setOnRefreshListener {
            loadFirstPage()
        }
    }

    /** 加载第一页数据 */
    private fun loadFirstPage() {
        loading = true
        currentPage = 1

        swipeRefresh.postDelayed({
            val newData = MockDataSource.loadPage(currentPage, pageSize)
            adapter.setNewData(newData)
            swipeRefresh.isRefreshing = false
            loading = false
        }, 600)
    }

    /** 加载更多数据（分页机制） */
    private fun loadMore() {
        loading = true
        currentPage++

        recyclerView.postDelayed({
            val more = MockDataSource.loadPage(currentPage, pageSize)
            adapter.addMoreData(more)
            loading = false
        }, 600)
    }

    /**
     * ⭐ 切换单列/双列布局
     */
    private fun toggleLayoutManager() {
        isSingleColumn = !isSingleColumn
        val spanCount = if (isSingleColumn) 1 else 2

        val layoutManager =
            StaggeredGridLayoutManager(spanCount, StaggeredGridLayoutManager.VERTICAL)

        recyclerView.layoutManager = layoutManager

        // ⭐ 优化：切换模式后自动滚动到顶部，避免布局错位
        recyclerView.post {
            recyclerView.scrollToPosition(0)
        }
    }

    /** ⭐创建菜单（右上角按钮） */
    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.main_menu, menu)
        return true
    }

    /** ⭐菜单点击事件处理 */
    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_toggle_layout -> {
                toggleLayoutManager()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
}
