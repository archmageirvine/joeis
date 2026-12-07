package irvine.oeis.a191;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.memory.MemorySequence;

/**
 * A191150 Hypersigma(n), definition 1: sum of the divisors of n plus the recursive sum of the divisors of the restricted divisors.
 * @author Gregory Morse
 */
public class A191150 extends MemorySequence {

  /** Construct the sequence. */
  public A191150() {
    super(1);
  }

  @Override
  protected Z computeNext() {
    final int n = size() + 1;
    if (n == 1) {
      return Z.ONE;
    }
    Z sum = Z.valueOf(n - 1);
    for (final Z d : Jaguar.factor(n).divisors()) {
      final int k = d.intValueExact();
      if (k < n) {
        sum = sum.add(a(k).add(d));
      }
    }
    return sum;
  }
}
