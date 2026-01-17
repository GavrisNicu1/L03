package com.example.galerieimaginiapp

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.fragment.app.Fragment

class ContentFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_content, container, false)

        // Am corectat 'Id' și ID-urile
        val imageView = view.findViewById<ImageView>(R.id.imageViewFragment)
        val textView = view.findViewById<TextView>(R.id.textViewFragment)

        val imagineResId = arguments?.getInt("imagine_id") ?: 0
        val descriere = arguments?.getString("descriere_text") ?: ""

        imageView.setImageResource(imagineResId)
        textView.text = descriere

        return view
    }

    companion object {
        fun newInstance(imagineId: Int, descriere: String): ContentFragment {
            val fragment = ContentFragment()
            val args = Bundle()
            args.putInt("imagine_id", imagineId)
            args.putString("descriere_text", descriere)
            fragment.arguments = args
            return fragment
        }
    }
}