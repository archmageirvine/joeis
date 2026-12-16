package irvine.oeis.a254;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A254940 Number of length n 1..(1+1) arrays with every leading partial sum divisible by 2, 3, 5, 7 or 11.
 * @author Gregory Morse
 */
public class A254940 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A254940() {
    super(Mode.ALPHABET, 2, Rule.DIVISIBLE, false, 2, 3, 5, 7, 11);
  }
}
