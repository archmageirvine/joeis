package irvine.oeis.a386;

import irvine.math.z.Z;
import irvine.oeis.memory.MemorySequence;

/**
 * A386705 a(n) = sum of the 2^(n-1) even positive integers having bit length 2*n and in which, when written in binary, each run of 0's is of exactly the same length as the run of 1's immediately before it.
 * @author Gregory Morse
 */
public class A386705 extends MemorySequence {

  /** Construct the sequence. */
  public A386705() {
    super(1);
  }

  @Override
  protected Z computeNext() {
    final int n = size() + 1;
    Z sum = Z.ZERO;
    for (int k = 1; k <= n; ++k) {
      final int rest = n - k;
      final int shift = 2 * n - k + Math.max(0, rest - 1);
      sum = sum.add(Z.ONE.shiftLeft(k).subtract(1).shiftLeft(shift));
      if (rest > 0) {
        sum = sum.add(a(rest));
      }
    }
    return sum;
  }
}
