package irvine.oeis.a088;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.a002.A002808;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A088737 Number of semiprime divisors of n-th composite number.
 * @author Gregory Morse
 */
public class A088737 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A088737() {
    super(1, new A002808(), A088737::count);
  }

  private static Z count(final Z n) {
    final FactorSequence fs = Jaguar.factor(n);
    final Z[] primes = fs.toZArray();
    Z result = Binomial.binomial(primes.length, 2);
    for (final Z p : primes) {
      if (fs.getExponent(p) >= 2) {
        result = result.add(1);
      }
    }
    return result;
  }
}
