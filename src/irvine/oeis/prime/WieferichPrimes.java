package irvine.oeis.prime;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * Primes p such that the base raised to p-1 is congruent to 1 modulo p^2.
 * @author Gregory Morse
 */
public class WieferichPrimes extends FilterSequence {

  /**
   * Construct the sequence.
   * @param base base
   */
  protected WieferichPrimes(final long base) {
    super(1, new A000040(), p -> Z.valueOf(base).modPow(p.subtract(1), p.square()).isOne());
  }
}
