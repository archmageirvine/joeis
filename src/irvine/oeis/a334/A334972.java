package irvine.oeis.a334;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.DivisorSumFilter;

/**
 * A334972 Bi-unitary admirable numbers: numbers k such that there is a proper bi-unitary divisor d of k such that bsigma(k) - 2*d = 2*k, where bsigma is the sum of bi-unitary divisors function (A188999).
 * @author Gregory Morse
 */
public class A334972 extends DivisorSumFilter {

  /** Construct the sequence. */
  public A334972() {
    super(Type.BIUNITARY, 1);
  }

  @Override
  protected boolean accept(final long n, final long sum) {
    final long d = sum / 2 - n;
    if ((sum & 1) != 0 || d <= 0 || d >= n || n % d != 0) {
      return false;
    }
    final FactorSequence fn = Jaguar.factor(n);
    final FactorSequence fd = Jaguar.factor(d);
    for (final Z p : fn.toZArray()) {
      final int e = fn.getExponent(p);
      final int j = fd.getExponent(p);
      if (2 * j == e) {
        return false;
      }
    }
    return true;
  }
}
