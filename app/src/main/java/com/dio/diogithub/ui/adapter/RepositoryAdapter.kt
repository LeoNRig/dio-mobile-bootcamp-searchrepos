package com.dio.diogithub.ui.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.dio.diogithub.R
import com.dio.diogithub.domain.Repository

class RepositoryAdapter(private val repositories: List<Repository>):
RecyclerView.Adapter<RepositoryAdapter.ViewHolder>(){

    var carItemLister: (Repository) -> Unit = {}
    var btnShareLister: (Repository) -> Unit = {}

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.repository_item, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val repo = repositories[position]
        holder.tvRepoName.text = repo.name

        holder.itemView.setOnClickListener {
            carItemLister(repo)
        }

        holder.btnShare.setOnClickListener {
            btnShareLister(repo)
        }

    }

    override fun getItemCount(): Int = repositories.size

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvRepoName: TextView = view.findViewById(R.id.tv_preco)
        val btnShare: ImageView = view.findViewById(R.id.iv_favorite)
    }

}