package irvine.oeis.a164;

import irvine.oeis.prime.ConsecutivePrimePowerFilter;

/**
 * A164129 Primes that are the sums of cubes of three consecutive primes.
 * @author Gregory Morse
 */
public class A164129 extends ConsecutivePrimePowerFilter {

  /** Construct the sequence. */
  public A164129() {
    super(3, 3, 0, 0, Mode.PRIME);
  }
}
