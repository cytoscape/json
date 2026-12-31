package org.cytoscape.io.internal.write.json.serializer;

import java.io.IOException;
import java.util.Locale;
import java.util.Set;

import org.cytoscape.view.presentation.property.values.NodeShape;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializerProvider;

/**
 * Writes a node shape as its Cytoscape.js name. Desktop names such as
 * ROUND_RECTANGLE become round-rectangle; PARALLELOGRAM becomes rhomboid.
 * Shapes Cytoscape.js doesn't have are written as rectangle, which is also
 * what Cytoscape draws for a shape it doesn't know.
 * 
 * The shapes are matched by name rather than by the NodeShapeVisualProperty
 * constants, so this works with versions of the API that don't have the
 * newer shapes.
 */
public class ShapeSerializer extends JsonSerializer<NodeShape> {

	static final String DEFAULT_SHAPE = "ellipse";
	static final String UNKNOWN_SHAPE = "rectangle";

	/** Node shapes Cytoscape.js 3.11 and later can draw. */
	static final Set<String> CYJS_SHAPES = Set.of(
			"rectangle", "round-rectangle", "ellipse", "triangle", "round-triangle",
			"diamond", "round-diamond", "pentagon", "round-pentagon", "hexagon", "round-hexagon",
			"heptagon", "round-heptagon", "octagon", "round-octagon", "tag", "round-tag",
			"rhomboid", "vee");

	@Override
	public void serialize(NodeShape value, JsonGenerator jgen, SerializerProvider provider)
			throws IOException, JsonProcessingException {
		jgen.writeString(toCytoscapeJs(value));
	}

	static String toCytoscapeJs(NodeShape value) {
		if (value == null)
			return DEFAULT_SHAPE;

		final String name = value.getSerializableString();
		if (name == null)
			return UNKNOWN_SHAPE;

		if (name.equalsIgnoreCase("PARALLELOGRAM"))
			return "rhomboid";

		final String cyjs = name.toLowerCase(Locale.ROOT).replace('_', '-');
		return CYJS_SHAPES.contains(cyjs) ? cyjs : UNKNOWN_SHAPE;
	}

	@Override
	public Class<NodeShape> handledType() {
		return NodeShape.class;
	}
}
