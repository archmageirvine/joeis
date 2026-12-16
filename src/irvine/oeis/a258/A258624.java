package irvine.oeis.a258;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A258624 Number of length n 1..(1+1) arrays with every leading partial sum divisible by 2, 3, 5 or 7.
 * @author Gregory Morse
 */
public class A258624 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A258624() {
    super(Mode.ALPHABET, 2, Rule.DIVISIBLE, false, 2, 3, 5, 7);
  }
}
