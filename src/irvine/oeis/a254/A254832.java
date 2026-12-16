package irvine.oeis.a254;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A254832 Number of length 5 1..(n+1) arrays with every leading partial sum divisible by 2, 3 or 5.
 * @author Gregory Morse
 */
public class A254832 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A254832() {
    super(Mode.LENGTH, 5, Rule.DIVISIBLE, false, 2, 3, 5);
  }
}
