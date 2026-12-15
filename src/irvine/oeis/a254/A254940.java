package irvine.oeis.a254;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A254940
 * @author Gregory Morse
 */
public class A254940 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A254940() {
    super(Mode.ALPHABET, 2, Rule.DIVISIBLE, false, 2, 3, 5, 7, 11);
  }
}
