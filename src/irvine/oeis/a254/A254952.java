package irvine.oeis.a254;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A254952
 * @author Gregory Morse
 */
public class A254952 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A254952() {
    super(Mode.LENGTH, 5, Rule.DIVISIBLE, false, 2, 3, 5, 7, 11);
  }
}
