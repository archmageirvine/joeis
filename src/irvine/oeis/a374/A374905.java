package irvine.oeis.a374;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a025.A025487;

/**
 * A374905 Least integers of their prime signature (A025487) whose divisors have an integer mean number of divisors.
 * @author Gregory Morse
 */
public class A374905 extends FilterSequence {

  /** Construct the sequence. */
  public A374905() {
    super(1, new A025487(), A374905::isIntegral);
  }

  private static boolean isIntegral(final Z k) {
    // The mean is the product of (e + 2) / 2 over the prime exponents e.
    final FactorSequence fs = Jaguar.factor(k);
    int twos = 0;
    for (final Z p : fs.toZArray()) {
      twos += Integer.numberOfTrailingZeros(fs.getExponent(p) + 2) - 1;
    }
    return twos >= 0;
  }
}
