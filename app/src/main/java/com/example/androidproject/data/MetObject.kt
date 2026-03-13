package com.example.androidproject.data

data class MetObject(
    val objectID: Int,
    val title: String,
    val artistDisplayName: String,
    val objectDate: String,
    val medium: String,
    val department: String,
    val dimensions: String,
    val primaryImageSmall: String,
    val culture: String,
    val creditLine: String,
    val repository: String,
    val objectURL: String
)

object MockData {
    val artworks = listOf(
        MetObject(
            objectID = 500,
            title = "Portrait of Benjamin Franklin",
            artistDisplayName = "Unknown",
            objectDate = "1800–1883",
            medium = "Silk",
            department = "The American Wing",
            dimensions = "11 3/4 x 10 in. (29.8 x 25.4 cm)",
            primaryImageSmall = "https://images.metmuseum.org/CRDImages/ad/web-large/25656.jpg",
            culture = "Japan",
            creditLine = "Gift of William H. Huntington, 1883",
            repository = "Metropolitan Museum of Art, New York, NY",
            objectURL = "https://www.metmuseum.org/art/collection/search/500"
        ),
        MetObject(
            objectID = 505,
            title = "Berry Dish",
            artistDisplayName = "Boston & Sandwich Glass Company",
            objectDate = "ca. 1867",
            medium = "Blown glass",
            department = "The American Wing",
            dimensions = "H. 4 1/2 in. (11.4 cm); Diam. 9 1/2 in. (24.1 cm)",
            primaryImageSmall = "https://images.metmuseum.org/CRDImages/ad/web-large/186771.jpg",
            culture = "American",
            creditLine = "Funds from various donors, 1967",
            repository = "Metropolitan Museum of Art, New York, NY",
            objectURL = "https://www.metmuseum.org/art/collection/search/505"
        ),
        MetObject(
            objectID = 620,
            title = "Bottle",
            artistDisplayName = "Unknown",
            objectDate = "ca. 1760",
            medium = "Opaque glass with enamel decoration",
            department = "The American Wing",
            dimensions = "H. 4 in. (10.2 cm)",
            primaryImageSmall = "https://images.metmuseum.org/CRDImages/ad/web-large/DP244527.jpg",
            culture = "British",
            creditLine = "Bequest of Mrs. J. Insley Blair, 1951",
            repository = "Metropolitan Museum of Art, New York, NY",
            objectURL = "https://www.metmuseum.org/art/collection/search/620"
        ),
        MetObject(
            objectID = 645,
            title = "Bottle",
            artistDisplayName = "Daniel Greatbatch",
            objectDate = "ca. 1849–58",
            medium = "Mottled brown earthenware",
            department = "The American Wing",
            dimensions = "H. 10 3/4 in. (27.3 cm)",
            primaryImageSmall = "https://images.metmuseum.org/CRDImages/ad/web-large/DP252537.jpg",
            culture = "American",
            creditLine = "Rogers Fund, 1914",
            repository = "Metropolitan Museum of Art, New York, NY",
            objectURL = "https://www.metmuseum.org/art/collection/search/645"
        ),
        MetObject(
            objectID = 756,
            title = "Bowl",
            artistDisplayName = "Unknown",
            objectDate = "1830–45",
            medium = "Lacy pressed glass",
            department = "The American Wing",
            dimensions = "H. 9 15/16 in. (25.2 cm)",
            primaryImageSmall = "https://images.metmuseum.org/CRDImages/ad/web-large/153426.jpg",
            culture = "American",
            creditLine = "Gift of Mrs. Charles W. Green, in memory of Dr. Charles W. Green, 1951",
            repository = "Metropolitan Museum of Art, New York, NY",
            objectURL = "https://www.metmuseum.org/art/collection/search/756"
        ),
        MetObject(
            objectID = 789,
            title = "Bowl",
            artistDisplayName = "Challinor, Taylor and Company",
            objectDate = "1870–90",
            medium = "Pressed purple marble glass",
            department = "The American Wing",
            dimensions = "H. 1 3/4 in. (4.4 cm); Diam. 4 in. (10.2 cm)",
            primaryImageSmall = "https://images.metmuseum.org/CRDImages/ad/web-large/182114.jpg",
            culture = "American",
            creditLine = "Gift of Mrs. Emily Winthrop Miles, 1946",
            repository = "Metropolitan Museum of Art, New York, NY",
            objectURL = "https://www.metmuseum.org/art/collection/search/789"
        )
    )
}