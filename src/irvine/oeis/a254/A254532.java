package irvine.oeis.a254;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A254532
 * @author Gregory Morse
 */
public class A254532 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A254532() {
    super(Mode.ALPHABET, 3, Rule.NONPRIME, false);
  }
}
