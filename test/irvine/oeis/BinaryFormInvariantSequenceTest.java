package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Compares binary-form invariant dimensions with direct weight enumeration.
 * @author Gregory Morse
 */
public class BinaryFormInvariantSequenceTest extends TestCase {

  private long weights(final int degree, final int order, final int target) {
    if (degree == 0) {
      return target == 0 ? 1 : 0;
    }
    long count = 0;
    for (int j = 0; j <= order && j * degree <= target; ++j) {
      count += weights(degree - 1, order - j, target - j * degree);
    }
    return count;
  }

  public void testDimensions() {
    for (int d = 2; d <= 8; ++d) {
      for (int step = 1; step <= 2; ++step) {
        final Sequence seq = new BinaryFormInvariantSequence(d, step);
        for (int i = 0; i <= 8; ++i) {
          final int n = i * step;
          final int center = n * d / 2;
          final Z count = ((n * d) & 1) == 0
            ? Z.valueOf(weights(d, n, center) - weights(d, n, center - 1)) : Z.ZERO;
          assertEquals(count, seq.next());
        }
      }
    }
  }
}
