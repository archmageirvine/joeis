package irvine.oeis.a241;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A241899 Numbers n equal to the sum of all the two-digit numbers formed without repetition from the digits of n.
 * @author Georg Fischer, Gregory Morse
 */
public class A241899 extends FiniteSequence {

  A241899(final int offset, final int width, final int limit) {
    super(offset, FINITE, new Z[0]);
    final int[] seen = new int[width == 2 ? 100 : 10000];
    // For m digits the sum is at most 2 * binomial(m, width) * (10^width - 1).
    for (int n = width == 2 ? 10 : 1000; n <= limit; ++n) {
      final int len = Integer.toString(n).length();
      int sum = 0;
      for (int mask = 1; mask < 1 << len; ++mask) {
        if (Integer.bitCount(mask) == width) {
          int forward = 0;
          int reverse = 0;
          int power = 1;
          int k = n;
          for (int bits = mask; bits != 0; bits >>>= 1) {
            if ((bits & 1) != 0) {
              forward += power * (k % 10);
              reverse = 10 * reverse + k % 10;
              power *= 10;
            }
            k /= 10;
          }
          if (seen[forward] != n) {
            sum += forward;
            seen[forward] = n;
          }
          if (seen[reverse] != n) {
            sum += reverse;
            seen[reverse] = n;
          }
        }
      }
      if (sum == n) {
        add(Z.valueOf(n));
      }
    }
  }

  /** Construct the sequence. */
  public A241899() {
    this(10, 2, 1188);
  }
}
