package irvine.math.graph;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests the corresponding class.
 * @author Gregory Morse
 */
public class CountMaximalCliquesTest extends TestCase {

  public void testSmallGraphs() {
    for (int n = 0; n <= 5; ++n) {
      final int limit = 1 << (n * (n - 1) / 2);
      for (int mask = 0; mask < limit; ++mask) {
        final Graph g = GraphFactory.create(n);
        int bit = 1;
        for (int i = 0; i < n; ++i) {
          for (int j = 0; j < i; ++j) {
            if ((mask & bit) != 0) {
              g.addEdge(i, j);
            }
            bit <<= 1;
          }
        }
        assertEquals(Z.valueOf(MaximalCliques.maximalCliques(g).size()), CountMaximalCliques.count(g));
      }
    }
  }

  public void testCycles() {
    for (int n = 63; n <= 65; ++n) {
      final Graph g = GraphFactory.create(n);
      for (int i = 0; i < n; ++i) {
        g.addEdge(i, (i + 1) % n);
      }
      assertEquals(Z.valueOf(n), CountMaximalCliques.count(g));
    }
  }
}
