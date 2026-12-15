package irvine.oeis.a254;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A254832
 * @author Gregory Morse
 */
public class A254832 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A254832() {
    super(Mode.LENGTH, 5, Rule.DIVISIBLE, false, 2, 3, 5);
  }
}
