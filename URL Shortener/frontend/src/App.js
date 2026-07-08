import React, { useState } from "react";
import axios from "axios";
import './App.css';


function UrlShortener() {
  const [url, setUrl] = useState("");
  const [shortCode, setShortCode] = useState("");
  const [validity, setValidity] = useState("");
  const [shortUrl, setShortUrl] = useState("");
  const [retrieveCode, setRetrieveCode] = useState("");

  const handleShorten = async (e) => {
    e.preventDefault();
    try {
      const response = await axios.post("http://localhost:8080/api/url/shorten", {
        url: url,
        shortCode: shortCode || null,
        validity: validity ? parseInt(validity) : null,
      });
      setShortUrl(response.data.shortLink);
    } catch (err) {
      alert("Error: " + (err.response?.data?.message || err.message));
    }
  };

  const handleRedirect = (e) => {
    e.preventDefault();
    // 🔥 FIXED: Your backend redirect is at /{shortCode}, not /api/url/...
    window.open(`http://localhost:8080/${retrieveCode}`, "_blank");
  };

  return (
    <div style={{ padding: "2rem", maxWidth: "500px", margin: "auto" }}>
      <h2>🔗 URL Shortener</h2>

      <form onSubmit={handleShorten}>
        <input
          type="text"
          placeholder="Enter Original URL"
          value={url}
          onChange={(e) => setUrl(e.target.value)}
          style={{ width: "100%", marginBottom: "0.5rem" }}
          required
        />
        <input
          type="text"
          placeholder="Custom Short Code (optional)"
          value={shortCode}
          onChange={(e) => setShortCode(e.target.value)}
          style={{ width: "100%", marginBottom: "0.5rem" }}
        />
        <input
          type="number"
          placeholder="Validity in minutes (optional)"
          value={validity}
          onChange={(e) => setValidity(e.target.value)}
          style={{ width: "100%", marginBottom: "0.5rem" }}
        />
        <button type="submit" style={{ width: "100%", padding: "0.5rem" }}>
          Shorten URL
        </button>
      </form>

      {shortUrl && (
        <div style={{ marginTop: "1rem" }}>
          <p>✅ Short URL:</p>
          <a href={shortUrl} target="_blank" rel="noopener noreferrer">
            {shortUrl}
          </a>
        </div>
      )}

      <hr style={{ margin: "2rem 0" }} />

      <h3>🔍 Retrieve / Redirect</h3>
      <form onSubmit={handleRedirect}>
        <input
          type="text"
          placeholder="Enter Short Code"
          value={retrieveCode}
          onChange={(e) => setRetrieveCode(e.target.value)}
          style={{ width: "100%", marginBottom: "0.5rem" }}
          required
        />
        <button type="submit" style={{ width: "100%", padding: "0.5rem" }}>
          Open Original URL
        </button>
      </form>
    </div>
  );
}

export default UrlShortener;
