package irvine.oeis.a254;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A254953 Number of length 6 1..(n+1) arrays with every leading partial sum divisible by 2, 3, 5, 7 or 11.
 * @author Gregory Morse
 */
public class A254953 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A254953() {
    super(Mode.LENGTH, 6, Rule.DIVISIBLE, false, 2, 3, 5, 7, 11);
  }
}
