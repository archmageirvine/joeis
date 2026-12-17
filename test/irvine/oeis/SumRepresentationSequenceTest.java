package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests the corresponding class.
 * @author Gregory Morse
 */
public class SumRepresentationSequenceTest extends TestCase {

  public void testSquares() {
    final Sequence seq = new SumRepresentationSequence(1, Z::square, Z::square);
    for (int n = 1; n <= 100; ++n) {
      int count = 0;
      for (int x = 0; x * x <= n; ++x) {
        for (int y = 0; y * y <= n; ++y) {
          if (x * x + y * y == n) {
            ++count;
          }
        }
      }
      assertEquals(Z.valueOf(count), seq.next());
    }
  }
}
