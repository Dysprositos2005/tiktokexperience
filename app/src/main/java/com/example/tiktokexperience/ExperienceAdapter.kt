package com.example.tiktokexperience

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide

class ExperienceAdapter(
    private val data: MutableList<ExperienceItem>
) : RecyclerView.Adapter<ExperienceAdapter.ExperienceViewHolder>() {

    inner class ExperienceViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val ivCover: ImageView = itemView.findViewById(R.id.ivCover)
        val tvTitle: TextView = itemView.findViewById(R.id.tvTitle)
        val ivAvatar: ImageView = itemView.findViewById(R.id.ivAvatar)
        val tvUserName: TextView = itemView.findViewById(R.id.tvUserName)
        val ivLike: ImageView = itemView.findViewById(R.id.ivLike)
        val tvLikeCount: TextView = itemView.findViewById(R.id.tvLikeCount)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ExperienceViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_experience, parent, false)
        return ExperienceViewHolder(view)
    }

    override fun onBindViewHolder(holder: ExperienceViewHolder, position: Int) {
        val item = data[position]

        holder.tvTitle.text = item.title
        holder.tvUserName.text = item.userName
        holder.tvLikeCount.text = item.likeCount.toString()

        val ctx = holder.itemView.context

        Glide.with(ctx)
            .load(item.imageUrl)
            .into(holder.ivCover)

        Glide.with(ctx)
            .load(item.avatarUrl)
            .circleCrop()
            .into(holder.ivAvatar)

        updateLikeUI(holder.ivLike, item.liked)

        holder.ivLike.setOnClickListener {
            item.liked = !item.liked
            if (item.liked) item.likeCount++ else item.likeCount--

            holder.tvLikeCount.text = item.likeCount.toString()
            updateLikeUI(holder.ivLike, item.liked)
        }
    }

    private fun updateLikeUI(view: ImageView, liked: Boolean) {
        if (liked) {
            view.setImageResource(android.R.drawable.btn_star_big_on)
        } else {
            view.setImageResource(android.R.drawable.btn_star_big_off)
        }
    }

    override fun getItemCount(): Int = data.size

    fun setNewData(list: List<ExperienceItem>) {
        data.clear()
        data.addAll(list)
        notifyDataSetChanged()
    }

    fun addMoreData(list: List<ExperienceItem>) {
        val start = data.size
        data.addAll(list)
        notifyItemRangeInserted(start, list.size)
    }
}
