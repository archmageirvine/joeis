package irvine.oeis.a254;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A254944 Number of length n 1..(5+1) arrays with every leading partial sum divisible by 2, 3, 5, 7 or 11.
 * @author Gregory Morse
 */
public class A254944 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A254944() {
    super(Mode.ALPHABET, 6, Rule.DIVISIBLE, false, 2, 3, 5, 7, 11);
  }
}
