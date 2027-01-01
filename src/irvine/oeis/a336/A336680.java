package irvine.oeis.a336;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.DivisorSumFilter;

/**
 * A336680 Exponential admirable numbers: numbers k such that there is a proper exponential divisor d of k such that esigma(k) - 2*d = 2*k, where esigma is the sum of exponential divisors function (A051377).
 * @author Gregory Morse
 */
public class A336680 extends DivisorSumFilter {

  /** Construct the sequence. */
  public A336680() {
    super(Type.EXPONENTIAL, 1);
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
      if (j == 0 || e % j != 0) {
        return false;
      }
    }
    return true;
  }
}
