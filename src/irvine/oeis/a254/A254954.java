package irvine.oeis.a254;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A254954
 * @author Gregory Morse
 */
public class A254954 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A254954() {
    super(Mode.LENGTH, 7, Rule.DIVISIBLE, false, 2, 3, 5, 7, 11);
  }
}
