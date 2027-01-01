package irvine.oeis.a128;

import irvine.oeis.FilterSequence;
import irvine.oeis.a002.A002385;

/**
 * A128375 Palindromic primes that start and end with 9.
 * @author Gregory Morse
 */
public class A128375 extends FilterSequence {

  /** Construct the sequence. */
  public A128375() {
    super(1, new A002385(), n -> n.mod(10) == 9);
  }
}
