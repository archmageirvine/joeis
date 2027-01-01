package irvine.oeis.a136;

import irvine.oeis.FilterSequence;
import irvine.oeis.a125.A125272;

/**
 * A136204 Primes p such that 3p-2 and 3p+2 are primes (see A125272) and its decimal representation ends in 7.
 * @author Gregory Morse
 */
public class A136204 extends FilterSequence {

  /** Construct the sequence. */
  public A136204() {
    super(1, new A125272(), p -> p.mod(10) == 7);
  }
}
