package irvine.oeis.a102;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A102852 Primes whose squares are congruent to 5 (modulo 19).
 * @author Gregory Morse
 */
public class A102852 extends FilterSequence {

  /** Construct the sequence. */
  public A102852() {
    super(1, new A000040(), k -> k.square().mod(19) == 5);
  }
}
