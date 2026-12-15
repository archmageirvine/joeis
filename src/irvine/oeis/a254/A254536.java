package irvine.oeis.a254;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A254536
 * @author Gregory Morse
 */
public class A254536 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A254536() {
    super(Mode.ALPHABET, 7, Rule.NONPRIME, false);
  }
}
