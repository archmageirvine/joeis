package irvine.oeis.a113;

import irvine.oeis.a002.A002385;
import irvine.oeis.base.DigitSequence;

/**
 * A113493 Digits of the concatenation of the first palindromic primes.
 * @author Gregory Morse
 */
public class A113493 extends DigitSequence {

  /** Construct the sequence. */
  public A113493() {
    super(1, new A002385());
  }
}
