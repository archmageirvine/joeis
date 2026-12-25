package irvine.oeis.a180;

import irvine.oeis.prime.ConsecutivePrimePowerFilter;

/**
 * A180441 First term of four consecutive primes whose average is a prime.
 * @author Gregory Morse
 */
public class A180441 extends ConsecutivePrimePowerFilter {

  /** Construct the sequence. */
  public A180441() {
    super(4, 1, 0, 1, Mode.AVERAGE);
  }
}
