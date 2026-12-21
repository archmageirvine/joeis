package irvine.oeis.a379;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A379669 Number of finite multisets of positive integers &gt; 1 with sum + product = n.
 * @author Gregory Morse
 */
public class A379669 extends LambdaSequence {

  // Choose the last element directly. Recurse only when two more elements fit.
  private static Z count(final long remaining, final long product, final long min, final int gap) {
    final long divisor = product + 1;
    Z sum = remaining / divisor >= min && remaining % divisor == 0 ? Z.ONE : Z.ZERO;
    for (long j = min; j <= remaining / j / product && (remaining - j) / (product * j + 1) >= j + gap; ++j) {
      sum = sum.add(count(remaining - j, product * j, j + gap, gap));
    }
    return sum;
  }

  /**
   * Construct the sequence.
   * @param offset first index
   * @param min least permitted element
   * @param distinct whether elements must be distinct
   */
  protected A379669(final int offset, final int min, final boolean distinct) {
    super(offset, n -> n == 1 ? Z.ONE : count(n, 1, min, distinct ? 1 : 0));
  }

  /** Construct the sequence. */
  public A379669() {
    this(0, 2, false);
  }
}
