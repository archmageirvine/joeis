package irvine.oeis.a135;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A135933 Primes whose integer square root remainder is not a prime.
 * @author Gregory Morse
 */
public class A135933 extends FilterSequence {

  /** Construct the sequence. */
  public A135933() {
    super(1, new A000040(), n -> !n.subtract(n.sqrt().square()).abs().isProbablePrime());
  }
}
