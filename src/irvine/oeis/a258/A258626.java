package irvine.oeis.a258;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A258626 Number of length n 1..(3+1) arrays with every leading partial sum divisible by 2, 3, 5 or 7.
 * @author Gregory Morse
 */
public class A258626 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A258626() {
    super(Mode.ALPHABET, 4, Rule.DIVISIBLE, false, 2, 3, 5, 7);
  }
}
