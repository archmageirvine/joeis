package irvine.oeis.a258;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A258632 Number of length 1 1..(n+1) arrays with every leading partial sum divisible by 2, 3, 5 or 7.
 * @author Gregory Morse
 */
public class A258632 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A258632() {
    super(Mode.LENGTH, 1, Rule.DIVISIBLE, false, 2, 3, 5, 7);
  }
}
