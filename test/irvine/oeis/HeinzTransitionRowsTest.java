package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.SymmetricFunctionTransition.Basis;
import junit.framework.TestCase;

/**
 * Test the interleaving of transition matrices.
 * @author Gregory Morse
 */
public class HeinzTransitionRowsTest extends TestCase {

  public void testInterleaving() {
    final Sequence rows = new HeinzTransitionRows(new SymmetricFunctionTransition(Basis.ELEMENTARY, Basis.ELEMENTARY, false));
    // Heinz numbers 7 and 8 correspond to (4) and (1,1,1).
    final int[] sizes = {1, 1, 2, 2, 3, 3, 5, 3, 5};
    final int[] positions = {0, 0, 0, 1, 0, 1, 0, 2, 1};
    for (int i = 0; i < sizes.length; ++i) {
      for (int j = 0; j < sizes[i]; ++j) {
        assertEquals(j == positions[i] ? Z.ONE : Z.ZERO, rows.next());
      }
    }
  }
}
