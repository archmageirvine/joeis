package irvine.oeis.a333;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.a332.A332994;

/**
 * A333791 Difference of sums of two subsets of divisors of n, those obtained by repeatedly dividing with the smallest remaining prime factor (A332993) and those obtained by repeatedly dividing with the largest remaining prime factor (A332994).
 * @author Gregory Morse
 */
public class A333791 extends CachedSequence {

  /** Construct the sequence. */
  public A333791() {
    super(1, A333791::difference);
  }

  private static Z difference(final Z n) {
    final FactorSequence fs = Jaguar.factor(n);
    return A332994.chainSum(n, fs, true).subtract(A332994.chainSum(n, fs, false));
  }
}
