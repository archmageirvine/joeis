package irvine.oeis.a254;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A254949 Number of length 2 1..(n+1) arrays with every leading partial sum divisible by 2, 3, 5, 7 or 11.
 * @author Gregory Morse
 */
public class A254949 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A254949() {
    super(Mode.LENGTH, 2, Rule.DIVISIBLE, false, 2, 3, 5, 7, 11);
  }
}
