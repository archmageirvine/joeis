package irvine.oeis.a349;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A349059 Number of weakly alternating ordered factorizations of n.
 * @author Gregory Morse
 */
public class A349059 extends CachedSequence {

  /** Construct the sequence. */
  public A349059() {
    super(1);
  }

  @Override
  protected Z compute(final Z n) {
    if (n.isOne()) {
      return Z.ONE;
    }
    final FactorSequence fs = Jaguar.factor(n);
    Z count = Z.ZERO;
    for (final Z d : fs.divisors()) {
      if (!d.isOne()) {
        final Z rest = n.divide(d);
        count = count.add(count(rest, d, true)).add(count(rest, d, false));
      }
    }
    // Remove the duplicate for each constant factorization.
    int exponent = 0;
    for (final Z p : fs.toZArray()) {
      exponent = Functions.GCD.i(exponent, fs.getExponent(p));
    }
    return count.subtract(Functions.SIGMA0.z(exponent));
  }

  private Z count(final Z n, final Z previous, final boolean increasing) {
    if (n.isOne()) {
      return Z.ONE;
    }
    Z count = Z.ZERO;
    for (final Z d : Jaguar.factor(n).divisors()) {
      if (!d.isOne() && (increasing ? d.compareTo(previous) >= 0 : d.compareTo(previous) <= 0)) {
        count = count.add(count(n.divide(d), d, !increasing));
      }
    }
    return count;
  }
}
