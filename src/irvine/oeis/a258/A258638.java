package irvine.oeis.a258;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A258638 Number of length 7 1..(n+1) arrays with every leading partial sum divisible by 2, 3, 5 or 7.
 * @author Gregory Morse
 */
public class A258638 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A258638() {
    super(Mode.LENGTH, 7, Rule.DIVISIBLE, false, 2, 3, 5, 7);
  }
}
