package irvine.oeis.a258;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A258623 Number of length n 1..(n+1) arrays with every leading partial sum divisible by 2, 3, 5 or 7.
 * @author Gregory Morse
 */
public class A258623 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A258623() {
    super(Mode.DIAGONAL, 0, Rule.DIVISIBLE, false, 2, 3, 5, 7);
  }
}
