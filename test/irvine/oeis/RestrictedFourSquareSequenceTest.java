package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests for restricted sums of four squares.
 * @author Gregory Morse
 */
public class RestrictedFourSquareSequenceTest extends TestCase {

  private static void check(final int multiplier, final int addend, final int signed, final RestrictedFourSquareSequence.Condition condition) {
    final Sequence seq = new RestrictedFourSquareSequence(0, multiplier, addend, signed, condition);
    for (int n = 0; n <= 66; ++n) {
      final int target = multiplier * n + addend;
      final int r = (int) Math.sqrt(target);
      long count = 0;
      for (int x = (signed & 1) == 0 ? 0 : -r; x <= r; ++x) {
        for (int y = (signed & 2) == 0 ? 0 : -r; y <= r; ++y) {
          for (int z = (signed & 4) == 0 ? 0 : -r; z <= r; ++z) {
            for (int w = (signed & 8) == 0 ? 0 : -r; w <= r; ++w) {
              if (x * x + y * y + z * z + w * w == target && condition.test(x, y, z, w)) {
                ++count;
              }
            }
          }
        }
      }
      assertEquals("n=" + n, Z.valueOf(count), seq.next());
    }
  }

  public void testNonnegative() {
    check(1, 0, 0, (x, y, z, w) -> true);
  }

  public void testSigned() {
    check(1, 0, 15, (x, y, z, w) -> x - 2 * y + 3 * z == w);
  }

  public void testOddNorms() {
    check(2, 1, 8, (x, y, z, w) -> x <= y && z >= Math.abs(w));
  }
}
