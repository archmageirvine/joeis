package irvine.oeis.a234;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a063.A063722;
import irvine.oeis.a063.A063723;

/**
 * A234974 Expected lengths of random walks along the edges of a Platonic solid (in the order cube, octahedron, dodecahedron, icosahedron) from one vertex to an opposing one.
 * @author Georg Fischer, Gregory Morse
 */
public class A234974 extends FiniteSequence {

  /** Construct the sequence. */
  public A234974() {
    super(1, FINITE, new Z[0]);
    final A063723 vertices = new A063723();
    final A063722 edges = new A063722();
    vertices.next(); // The tetrahedron has no opposite vertex.
    edges.next();
    Z size;
    while ((size = vertices.next()) != null) {
      final int v = size.intValue();
      final int q = 2 * edges.next().intValue() / v;
      // Shells adjacent to the poles contain q vertices. In the cubic
      // case all intermediate shells have 2q, otherwise none are needed.
      final int distance = q == 3 ? 2 + (v - 2) / (2 * q) : 1 + (v - 2) / q;
      // Each shell is equipotential. The outer two cuts have q edges and
      // the others 2q. Half the commute time is edges times resistance.
      add(Z.valueOf((long) v * (distance + 2) / 4));
    }
  }
}
