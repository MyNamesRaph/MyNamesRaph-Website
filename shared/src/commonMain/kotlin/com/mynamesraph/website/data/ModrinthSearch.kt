package com.mynamesraph.website.data

import kotlinx.serialization.Serializable

@Serializable
data class ModrinthSearch(
    val hits: List<Project>,
    val offset: Int,
    val limit: Int,
    val total_hits: Int
)

@Serializable
data class Project(
    val project_id: String,
    val project_type: String,
    val slug: String,
    val author: String,
    val author_id: String,
    val organization: String?,
    val organization_id: String?,
    val title: String,
    val description: String,
    val categories: List<String>,
    val display_categories: List<String>,
    val versions: List<String>,
    val downloads: Int,
    val follows: Int,
    val icon_url: String,
    val date_created: String,
    val date_modified: String,
    val latest_version: String,
    val license: String?,
    val client_side: String?,
    val server_side: String?,
    val gallery: List<String>,
    val featured_gallery: String?,
    val color: Int
)