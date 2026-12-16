package irvine.oeis.a258;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A258630 Number of length n 1..(7+1) arrays with every leading partial sum divisible by 2, 3, 5 or 7.
 * @author Gregory Morse
 */
public class A258630 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A258630() {
    super(Mode.ALPHABET, 8, Rule.DIVISIBLE, false, 2, 3, 5, 7);
  }
}
