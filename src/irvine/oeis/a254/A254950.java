package irvine.oeis.a254;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A254950 Number of length 3 1..(n+1) arrays with every leading partial sum divisible by 2, 3, 5, 7 or 11.
 * @author Gregory Morse
 */
public class A254950 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A254950() {
    super(Mode.LENGTH, 3, Rule.DIVISIBLE, false, 2, 3, 5, 7, 11);
  }
}
