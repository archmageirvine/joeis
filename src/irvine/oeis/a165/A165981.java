package irvine.oeis.a165;

import irvine.oeis.prime.ConsecutivePrimePowerFilter;

/**
 * A165981 Primes p which are equal to 2 plus the sum of three consecutive primes.
 * @author Gregory Morse
 */
public class A165981 extends ConsecutivePrimePowerFilter {

  /** Construct the sequence. */
  public A165981() {
    super(3, 1, 2, 0, Mode.PRIME);
  }
}
