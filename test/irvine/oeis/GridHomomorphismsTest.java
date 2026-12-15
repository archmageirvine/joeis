package irvine.oeis;

import irvine.math.graph.GraphFactory;
import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Test grid homomorphisms on small target graphs.
 * @author Gregory Morse
 */
public class GridHomomorphismsTest extends TestCase {

  public void testPaths() {
    final Sequence s = new GridHomomorphisms(GraphFactory.complete(3), 1);
    for (int n = 1; n <= 24; ++n) {
      assertEquals(Z.THREE.shiftLeft(n - 1), s.next());
    }
  }

  public void testBipartite() {
    final Sequence s = new GridHomomorphisms(GraphFactory.complete(2), 0);
    for (int n = 1; n <= 12; ++n) {
      assertEquals(Z.TWO, s.next());
    }
  }

  public void testCycle() {
    // C4 is K(2,2), hence either orientation and two choices per cell.
    final Sequence s = new GridHomomorphisms(GraphFactory.grid(2, 2), -1);
    for (int d = 2; d <= 12; ++d) {
      for (int j = 1; j < d; ++j) {
        assertEquals(Z.ONE.shiftLeft(1 + j * (d - j)), s.next());
      }
    }
  }
}
