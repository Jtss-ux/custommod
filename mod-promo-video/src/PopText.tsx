import React from "react";
import { spring, useCurrentFrame, useVideoConfig, interpolate } from "remotion";

export const PopText: React.FC<{ text: string; delay?: number }> = ({ text, delay = 0 }) => {
  const frame = useCurrentFrame();
  const { fps } = useVideoConfig();

  const scale = spring({
    frame: frame - delay,
    fps,
    config: { mass: 0.5, stiffness: 200, damping: 10 },
  });

  const opacity = interpolate(frame - delay, [0, 5], [0, 1], { extrapolateRight: "clamp" });

  // Hide the text after 40 frames to allow the next text to pop in
  const exitOpacity = interpolate(frame - delay, [40, 45], [1, 0], { extrapolateRight: "clamp" });

  return (
    <h1 style={{
      transform: `scale(${scale})`,
      opacity: opacity * exitOpacity,
      fontFamily: "Arial, sans-serif",
      fontSize: "100px",
      fontWeight: 900,
      color: "#FFEA00", // Viral yellow text
      WebkitTextStroke: "6px black",
      textTransform: "uppercase",
      textAlign: "center",
      margin: 0,
      position: "absolute",
      top: "40%",
      width: "100%",
      textShadow: "10px 10px 20px rgba(0,0,0,0.8)"
    }}>
      {text}
    </h1>
  );
};
