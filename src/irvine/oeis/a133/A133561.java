package irvine.oeis.a133;

import irvine.oeis.prime.ConsecutivePrimePowerFilter;

/**
 * A133561 Numbers n for which sum of squares of seven consecutive primes(n,n+1,n+2,n+3,n+4,n+5,n+6) is prime.
 * @author Gregory Morse
 */
public class A133561 extends ConsecutivePrimePowerFilter {

  /** Construct the sequence. */
  public A133561() {
    super(7, 2, 0, -1, Mode.PRIME);
  }
}
