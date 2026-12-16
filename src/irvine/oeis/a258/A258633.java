package irvine.oeis.a258;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A258633 Number of length 2 1..(n+1) arrays with every leading partial sum divisible by 2, 3, 5 or 7.
 * @author Gregory Morse
 */
public class A258633 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A258633() {
    super(Mode.LENGTH, 2, Rule.DIVISIBLE, false, 2, 3, 5, 7);
  }
}
