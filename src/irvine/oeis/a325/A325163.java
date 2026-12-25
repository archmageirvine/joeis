package irvine.oeis.a325;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.HeinzWords;

/**
 * A325163 Heinz number of the inner lining partition of the integer partition with Heinz number n.
 * @author Gregory Morse
 */
public class A325163 extends HeinzWords {

  /** Construct the sequence. */
  public A325163() {
    super(A325163::lining);
  }

  private static Z lining(final int[] p) {
    Z result = Z.ONE;
    long sum = 0;
    for (final int part : p) {
      sum += part;
    }
    for (int k = 0; sum > 0; ++k) {
      long inner = 0;
      for (int j = k + 1; j < p.length && p[j] > k + 1; ++j) {
        inner += p[j] - k - 1;
      }
      result = result.multiply(Functions.PRIME.z(sum - inner));
      sum = inner;
    }
    return result;
  }
}
