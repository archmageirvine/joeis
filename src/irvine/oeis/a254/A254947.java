package irvine.oeis.a254;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A254947
 * @author Gregory Morse
 */
public class A254947 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A254947() {
    super(Mode.ARRAY, 0, Rule.DIVISIBLE, false, 2, 3, 5, 7, 11);
  }
}
