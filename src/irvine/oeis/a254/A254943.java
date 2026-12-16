package irvine.oeis.a254;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A254943 Number of length n 1..(4+1) arrays with every leading partial sum divisible by 2, 3, 5, 7 or 11.
 * @author Gregory Morse
 */
public class A254943 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A254943() {
    super(Mode.ALPHABET, 5, Rule.DIVISIBLE, false, 2, 3, 5, 7, 11);
  }
}
