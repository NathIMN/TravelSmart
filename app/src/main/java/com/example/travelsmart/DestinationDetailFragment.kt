package com.example.travelsmart

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.fragment.app.Fragment

class DestinationDetailFragment : Fragment() {

    private var destination: Destination? = null

    companion object {
        private const val ARG_DESTINATION = "destination"

        fun newInstance(destination: Destination): DestinationDetailFragment {
            val fragment = DestinationDetailFragment()
            val args = Bundle()
            args.putParcelable(ARG_DESTINATION, destination)
            fragment.arguments = args
            return fragment
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            destination = it.getParcelable(ARG_DESTINATION)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_destination_detail, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        destination?.let { dest ->
            setupViews(view, dest)
        }
    }

    private fun setupViews(view: View, destination: Destination) {
        val imageView = view.findViewById<ImageView>(R.id.destinationImage)
        val titleText = view.findViewById<TextView>(R.id.destinationTitle)
        val descriptionText = view.findViewById<TextView>(R.id.destinationDescription)
        val safetyText = view.findViewById<TextView>(R.id.safetyStatus)
        val detailsText = view.findViewById<TextView>(R.id.destinationDetails)
        val backButton = view.findViewById<ImageView>(R.id.backButton)

        imageView.setImageResource(destination.imageResource)
        titleText.text = destination.name
        descriptionText.text = destination.shortDescription
        safetyText.text = destination.safetyLevel
        detailsText.text = destination.fullDescription

        val safetyColor = when (destination.safetyLevel) {
            "Very Safe", "Safe" -> R.color.green
            "Moderate" -> R.color.orange
            else -> R.color.red
        }
        safetyText.setTextColor(resources.getColor(safetyColor))

        backButton.setOnClickListener {
            (activity as? SearchActivity)?.let { act ->
                act.findViewById<View>(R.id.topBar).visibility = View.VISIBLE
                act.findViewById<View>(R.id.navBar).visibility = View.VISIBLE
            }
            parentFragmentManager.popBackStack()
        }
    }
}