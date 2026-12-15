package irvine.oeis.a254;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A254941
 * @author Gregory Morse
 */
public class A254941 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A254941() {
    super(Mode.ALPHABET, 3, Rule.DIVISIBLE, false, 2, 3, 5, 7, 11);
  }
}
