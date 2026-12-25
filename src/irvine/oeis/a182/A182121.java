package irvine.oeis.a182;

import irvine.oeis.prime.ConsecutivePrimePowerFilter;

/**
 * A182121 Primes p such that the sum of both three and five consecutive primes starting with p is prime.
 * @author Gregory Morse
 */
public class A182121 extends ConsecutivePrimePowerFilter {

  /** Construct the sequence. */
  public A182121() {
    super(5, 1, 0, 1, Mode.THREE_AND_FIVE);
  }
}
