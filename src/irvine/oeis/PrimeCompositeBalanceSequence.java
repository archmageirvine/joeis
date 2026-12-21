package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.a000.A000040;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * Iterate an affine map until primes and composites are equally numerous, including the initial prime.
 * @author Gregory Morse
 */
public class PrimeCompositeBalanceSequence extends SimpleTransformSequence {

  /**
   * Construct the stopping times.
   * @param skip number of initial primes omitted
   * @param multiplier linear coefficient
   * @param addend constant coefficient
   */
  protected PrimeCompositeBalanceSequence(final int skip, final int multiplier, final int addend) {
    super(1, new A000040().skip(skip), p -> {
      Z x = p;
      long balance = 1;
      long steps = 0;
      do {
        x = x.multiply(multiplier).add(addend);
        balance += x.isPrime() ? 1 : -1;
        ++steps;
      } while (balance != 0);
      return Z.valueOf(steps);
    });
  }
}
