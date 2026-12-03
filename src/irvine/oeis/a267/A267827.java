package irvine.oeis.a267;

import irvine.math.z.Z;
import irvine.oeis.memory.MemorySequence;

/**
 * A267827 Number of closed indecomposable linear lambda terms with 2n+1 applications and abstractions.
 * @author Gregory Morse
 */
public class A267827 extends MemorySequence {

  @Override
  protected Z computeNext() {
    final int n = size();
    if (n == 0) {
      return Z.ONE;
    }
    // The highest powers of t in A291843 give this scalar convolution.
    Z sum = Z.ZERO;
    for (int k = 0; k < n; ++k) {
      sum = sum.add(a(k).multiply(a(n - 1 - k)));
    }
    return sum.multiply(3L * n - 1);
  }
}
