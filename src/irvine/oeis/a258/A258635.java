package irvine.oeis.a258;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A258635 Number of length 4 1..(n+1) arrays with every leading partial sum divisible by 2, 3, 5 or 7.
 * @author Gregory Morse
 */
public class A258635 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A258635() {
    super(Mode.LENGTH, 4, Rule.DIVISIBLE, false, 2, 3, 5, 7);
  }
}
