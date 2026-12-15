package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Test consecutive equality pattern avoidance.
 * @author Gregory Morse
 */
public class RestrictedGrowthAvoidanceTest extends TestCase {

  public void testDistinctNeighbors() {
    // At most two letters forces alternation; with three letters, each
    // further position can take either letter other than its predecessor.
    final Sequence seq = new RestrictedGrowthAvoidance(true, "aa");
    for (final int value : new int[] {1, 1, 1, 1, 2, 1, 1, 2, 4, 1}) {
      assertEquals(Z.valueOf(value), seq.next());
    }
  }

  public void testConstantWords() {
    final Sequence seq = new RestrictedGrowthAvoidance(false, "ab");
    for (int k = 0; k < 10; ++k) {
      assertEquals(Z.ONE, seq.next());
    }
  }
}
