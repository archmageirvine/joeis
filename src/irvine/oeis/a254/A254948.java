package irvine.oeis.a254;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A254948
 * @author Gregory Morse
 */
public class A254948 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A254948() {
    super(Mode.LENGTH, 1, Rule.DIVISIBLE, false, 2, 3, 5, 7, 11);
  }
}
