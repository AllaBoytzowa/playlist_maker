package com.example.playlistmaker.song

import android.util.TypedValue
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.load.resource.bitmap.RoundedCorners
import com.example.playlistmaker.R
import com.example.playlistmaker.models.Track
import org.w3c.dom.Text

class SongViewHolder(itemView: View): RecyclerView.ViewHolder(itemView) {

    private val poster: ImageView = itemView.findViewById<ImageView>(R.id.poster)
    private val songName: TextView = itemView.findViewById<TextView>(R.id.songName)
    private val singerName: TextView = itemView.findViewById<TextView>(R.id.singerName)
    private val songTime: TextView = itemView.findViewById<TextView>(R.id.songTime)

    fun bind(item: Track){
        Glide
            .with(itemView)
            .load(item.artworkUrl100)
            .placeholder(R.drawable.placeholder)
            .fitCenter()
            .transform(RoundedCorners(
                TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP,
                    2F,itemView.context.resources.displayMetrics).toInt())
            )
            .into(poster)

        songName.text = item.trackName
        singerName.text = item.artistName
        songTime.text = item.trackTime
    }
}