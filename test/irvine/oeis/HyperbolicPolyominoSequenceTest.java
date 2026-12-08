package irvine.oeis;

import irvine.math.graph.HyperbolicTiling;
import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Check finite-tiling counts with exact enumeration at and after the
 * first size with a pair of edge-adjacent dual faces.
 * @author Gregory Morse
 */
public class HyperbolicPolyominoSequenceTest extends TestCase {

  public void testTwoFaces() {
    final HyperbolicTiling tiling = new HyperbolicTiling(6, 4);
    final int[][] expected = {{1, 1, 3, 19, 105, 763}, {1, 1, 3, 12, 61, 398}};
    for (int j = 0; j < expected.length; ++j) {
      final Sequence seq = new HyperbolicPolyominoSequence(1, 6, 4, j == 0);
      for (int k = 0; k < expected[j].length; ++k) {
        final Z value = Z.valueOf(expected[j][k]);
        assertEquals(value, tiling.count(k + 1, j == 0));
        assertEquals(value, seq.next());
      }
    }
  }

  public void testExactContinuation() {
    // The first pair of triangles in the dual fits at n=4. Size 5
    // exercises the enumerative continuation, not the short formula.
    final Sequence free = new HyperbolicPolyominoSequence(1, 8, 3, false);
    final Sequence oriented = new HyperbolicPolyominoSequence(1, 8, 3, true);
    final int[] freeCounts = {1, 1, 4, 14, 85};
    final int[] orientedCounts = {1, 1, 4, 22, 145};
    for (int k = 0; k < freeCounts.length; ++k) {
      assertEquals(Z.valueOf(freeCounts[k]), free.next());
      assertEquals(Z.valueOf(orientedCounts[k]), oriented.next());
    }
  }
}
