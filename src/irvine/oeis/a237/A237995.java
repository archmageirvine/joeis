package irvine.oeis.a237;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A237995 Primes p such that  p^4 - p^3 - 1 is also prime.
 * @author Gregory Morse
 */
public class A237995 extends FilterSequence {

  /** Construct the sequence. */
  public A237995() {
    super(1, new A000040(), n -> n.pow(4).subtract(n.pow(3)).subtract(1).isProbablePrime());
  }
}
