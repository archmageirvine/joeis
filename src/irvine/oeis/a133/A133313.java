package irvine.oeis.a133;

import irvine.oeis.FilterSequence;
import irvine.oeis.a125.A125272;

/**
 * A133313 Primes p such that 3p-2 and 3p+2 are primes (see A125272) and its decimal representation finishes with 3.
 * @author Gregory Morse
 */
public class A133313 extends FilterSequence {

  /** Construct the sequence. */
  public A133313() {
    super(1, new A125272(), p -> p.mod(10) == 3);
  }
}
