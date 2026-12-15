package irvine.oeis.a254;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A254537
 * @author Gregory Morse
 */
public class A254537 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A254537() {
    super(Mode.ALPHABET, 8, Rule.NONPRIME, false);
  }
}
