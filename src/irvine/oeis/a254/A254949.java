package irvine.oeis.a254;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A254949
 * @author Gregory Morse
 */
public class A254949 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A254949() {
    super(Mode.LENGTH, 2, Rule.DIVISIBLE, false, 2, 3, 5, 7, 11);
  }
}
