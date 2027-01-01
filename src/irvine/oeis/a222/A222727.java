package irvine.oeis.a222;

import irvine.oeis.FilterSequence;
import irvine.oeis.a002.A002385;

/**
 * A222727 Palindromic primes starting with a digit 7.
 * @author Gregory Morse
 */
public class A222727 extends FilterSequence {

  /** Construct the sequence. */
  public A222727() {
    super(1, new A002385(), k -> k.mod(10) == 7);
  }
}
