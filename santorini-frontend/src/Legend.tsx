import React from "react";

const Legend: React.FC = () => {
  return (
    <div className="legend" style={{ marginTop: "20px", textAlign: "center" }}>
      <h3>Legend</h3>
      <div style={{ display: "flex", justifyContent: "center", gap: "20px" }}>
        <div style={{ display: "flex", alignItems: "center" }}>
          <div
            style={{
              width: "20px",
              height: "20px",
              backgroundColor: "#d3d3d3",
              marginRight: "5px",
              borderRadius: "4px",
            }}
          />
          <span>1 Level Tower</span>
        </div>
        <div style={{ display: "flex", alignItems: "center" }}>
          <div
            style={{
              width: "20px",
              height: "20px",
              backgroundColor: "#a9a9a9",
              marginRight: "5px",
              borderRadius: "4px",
            }}
          />
          <span>2 Level Tower</span>
        </div>
        <div style={{ display: "flex", alignItems: "center" }}>
          <div
            style={{
              width: "20px",
              height: "20px",
              backgroundColor: "#696969",
              marginRight: "5px",
              borderRadius: "4px",
            }}
          />
          <span>3 Level Tower</span>
        </div>
        <div style={{ display: "flex", alignItems: "center" }}>
          <div
            style={{
              width: "20px",
              height: "20px",
              backgroundColor: "black",
              marginRight: "5px",
              borderRadius: "50%",
            }}
          />
          <span>Dome</span>
        </div>
      </div>
    </div>
  );
};

export default Legend;
