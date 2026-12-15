package irvine.oeis.a254;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A254533
 * @author Gregory Morse
 */
public class A254533 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A254533() {
    super(Mode.ALPHABET, 4, Rule.NONPRIME, false);
  }
}
