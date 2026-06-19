import React from "react";
import { AbsoluteFill, Sequence, Img, staticFile, interpolate, useCurrentFrame } from "remotion";
import { PopText } from "./PopText";

const AnimatedBackground: React.FC<{ src: string }> = ({ src }) => {
  const frame = useCurrentFrame();
  // Slow zoom effect
  const scale = interpolate(frame, [0, 300], [1.1, 1.3], { extrapolateRight: "clamp" });
  return (
    <AbsoluteFill style={{ overflow: "hidden", backgroundColor: "black" }}>
      <Img 
        src={staticFile(src)} 
        style={{ 
          width: "100%", 
          height: "100%", 
          objectFit: "cover", 
          transform: `scale(${scale})`,
          opacity: 0.6 // Darken background so text pops
        }} 
      />
    </AbsoluteFill>
  );
};

export const MainComposition: React.FC = () => {
  return (
    <AbsoluteFill style={{ backgroundColor: "#111" }}>
      
      {/* Background Shots */}
      <Sequence from={0} durationInFrames={300}>
        <AnimatedBackground src="ore.png" />
      </Sequence>
      
      <Sequence from={300} durationInFrames={300}>
        <AnimatedBackground src="hammer.png" />
      </Sequence>

      {/* The Hook: 0 - 2.5 Seconds */}
      <Sequence from={0} durationInFrames={150}>
        <PopText text="I coded a mod" delay={0} />
        <PopText text="in 90 minutes" delay={45} />
        <PopText text="and it's INSANE" delay={90} />
      </Sequence>

      {/* The Body: 2.5 - 8 Seconds */}
      <Sequence from={150} durationInFrames={330}>
        <PopText text="Glowing Custom Ore!" delay={0} />
        <PopText text="3x3 Raytrace Hammer!" delay={60} />
        <PopText text="Fully 3D Modelled" delay={120} />
        <PopText text="Watch this break..." delay={180} />
      </Sequence>

      {/* Outro: 8 - 10 Seconds */}
      <Sequence from={480} durationInFrames={120}>
        <PopText text="Drop a sub to play it!" delay={0} />
      </Sequence>

    </AbsoluteFill>
  );
};
