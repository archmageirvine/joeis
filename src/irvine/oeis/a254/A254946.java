package irvine.oeis.a254;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A254946 Number of length n 1..(7+1) arrays with every leading partial sum divisible by 2, 3, 5, 7 or 11.
 * @author Gregory Morse
 */
public class A254946 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A254946() {
    super(Mode.ALPHABET, 8, Rule.DIVISIBLE, false, 2, 3, 5, 7, 11);
  }
}
