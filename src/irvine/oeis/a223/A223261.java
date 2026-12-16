package irvine.oeis.a223;

import irvine.math.graph.Graph;
import irvine.math.graph.GraphFactory;
import irvine.math.z.Z;
import irvine.oeis.GridHomomorphisms;

/**
 * A223261 Rolling icosahedron footprints: number of nX6 0..11 arrays starting with 0 where 0..11 label vertices of an icosahedron and every array movement to a horizontal or vertical neighbor moves along an icosahedral edge.
 * @author Gregory Morse
 */
public class A223261 extends GridHomomorphisms {

  private static Graph icosahedron() {
    final Graph g = GraphFactory.create(12);
    for (int j = 0; j < 5; ++j) {
      final int k = (j + 1) % 5;
      g.addEdge(10, j);
      g.addEdge(11, j + 5);
      g.addEdge(j, k);
      g.addEdge(j + 5, k + 5);
      g.addEdge(j, j + 5);
      g.addEdge(k, j + 5);
    }
    return g;
  }

  /**
   * Construct the sequence.
   * @param width grid width or -1 for the array
   */
  protected A223261(final int width) {
    super(icosahedron(), width);
  }

  /** Construct the sequence. */
  public A223261() {
    this(6);
  }

  @Override
  public Z next() {
    return super.next().divide(12);
  }
}
