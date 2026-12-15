package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests the two complementary lists, including their endpoints.
 * @author Gregory Morse
 */
public class SquareResiduesTest extends TestCase {

  public void testResidues() {
    for (int m = 1; m <= 257; ++m) {
      final Sequence squares = new SquareResidues(m, true);
      final Sequence nonsquares = new SquareResidues(m, false);
      for (int r = 0; r < m; ++r) {
        boolean square = false;
        for (int j = 0; j < m; ++j) {
          if (j * j % m == r) {
            square = true;
            break;
          }
        }
        assertEquals(Z.valueOf(r), (square ? squares : nonsquares).next());
      }
      assertNull(squares.next());
      assertNull(nonsquares.next());
    }
  }
}
