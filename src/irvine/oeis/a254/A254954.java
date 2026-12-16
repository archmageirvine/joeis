package irvine.oeis.a254;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A254954 Number of length 7 1..(n+1) arrays with every leading partial sum divisible by 2, 3, 5, 7 or 11.
 * @author Gregory Morse
 */
public class A254954 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A254954() {
    super(Mode.LENGTH, 7, Rule.DIVISIBLE, false, 2, 3, 5, 7, 11);
  }
}
