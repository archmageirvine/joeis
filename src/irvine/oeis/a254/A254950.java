package irvine.oeis.a254;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A254950
 * @author Gregory Morse
 */
public class A254950 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A254950() {
    super(Mode.LENGTH, 3, Rule.DIVISIBLE, false, 2, 3, 5, 7, 11);
  }
}
