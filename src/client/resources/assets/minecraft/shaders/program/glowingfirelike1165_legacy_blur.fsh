#version 150

uniform sampler2D DiffuseSampler;

in vec2 texCoord;
in vec2 sampleStep;

out vec4 fragColor;

void main() {
    vec4 blurred = vec4(0.0);
    for (float radius = -2.0; radius <= 2.0; radius += 1.0) {
        blurred += texture(DiffuseSampler, texCoord + sampleStep * radius);
    }
    fragColor = vec4(blurred.rgb / 5.0, blurred.a);
}
