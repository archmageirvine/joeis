package irvine.oeis.a254;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A254951
 * @author Gregory Morse
 */
public class A254951 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A254951() {
    super(Mode.LENGTH, 4, Rule.DIVISIBLE, false, 2, 3, 5, 7, 11);
  }
}
