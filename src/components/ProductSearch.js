import React, { useState } from "react";
import axios from "axios";

const ProductSearch = () => {
  const [query, setQuery] = useState("");
  const [suggestions, setSuggestions] = useState([]);
  const API_URL = "http://localhost:8080/api/products/search";

  const handleInputChange = async (e) => {
    const value = e.target.value;
    setQuery(value);

    
    if (value.length > 3) {
      try {
        const response = await axios.get(`${API_URL}?name=${value}`);
        setSuggestions(response.data);
      } catch (error) {
        console.error("Error fetching suggestions:", error);
      }
    } else {
      setSuggestions([]);
    }
  };

  return (
    <div style={{ textAlign: "center", marginTop: "50px" }}>
      <h2>Product Search</h2>
      <input
        type="text"
        value={query}
        placeholder="Type product name..."
        onChange={handleInputChange}
        style={{
          padding: "10px",
          width: "300px",
          borderRadius: "8px",
          border: "1px solid #ccc",
        }}
      />

      {suggestions.length > 0 && (
        <ul
          style={{
            listStyle: "none",
            marginTop: "10px",
            textAlign: "left",
            display: "inline-block",
          }}
        >
          {suggestions.map((name, index) => (
            <li
              key={index}
              style={{
                padding: "8px",
                backgroundColor: "#f4f4f4",
                marginBottom: "5px",
                borderRadius: "5px",
              }}
            >
              {name}
            </li>
          ))}
        </ul>
      )}
    </div>
  );
};

export default ProductSearch;
