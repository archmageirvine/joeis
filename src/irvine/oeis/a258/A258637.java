package irvine.oeis.a258;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A258637 Number of length 6 1..(n+1) arrays with every leading partial sum divisible by 2, 3, 5 or 7.
 * @author Gregory Morse
 */
public class A258637 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A258637() {
    super(Mode.LENGTH, 6, Rule.DIVISIBLE, false, 2, 3, 5, 7);
  }
}
