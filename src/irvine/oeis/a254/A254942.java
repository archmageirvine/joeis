package irvine.oeis.a254;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A254942 Number of length n 1..(3+1) arrays with every leading partial sum divisible by 2, 3, 5, 7 or 11.
 * @author Gregory Morse
 */
public class A254942 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A254942() {
    super(Mode.ALPHABET, 4, Rule.DIVISIBLE, false, 2, 3, 5, 7, 11);
  }
}
