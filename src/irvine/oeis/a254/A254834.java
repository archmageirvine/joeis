package irvine.oeis.a254;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A254834
 * @author Gregory Morse
 */
public class A254834 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A254834() {
    super(Mode.LENGTH, 7, Rule.DIVISIBLE, false, 2, 3, 5);
  }
}
