package irvine.oeis.a400;

import irvine.oeis.FilterSequence;
import irvine.oeis.a246.A246655;

/**
 * A400074 Primes powers (A246655) congruent to 1 or 4 mod 5.
 * @author Gregory Morse
 */
public class A400074 extends FilterSequence {

  /** Construct the sequence. */
  public A400074() {
    super(1, new A246655(), k -> k.mod(5) == 1 || k.mod(5) == 4);
  }
}
