package irvine.oeis.a095;

import irvine.oeis.FilterSequence;
import irvine.oeis.a094.A094202;

/**
 * A095730 Primes p whose Zeckendorf-expansion A014417(p) is palindromic.
 * @author Gregory Morse
 */
public class A095730 extends FilterSequence {

  /** Construct the sequence. */
  public A095730() {
    super(1, new A094202(), PRIME);
  }
}
