package irvine.oeis.a254;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A254833 Number of length 6 1..(n+1) arrays with every leading partial sum divisible by 2, 3 or 5.
 * @author Gregory Morse
 */
public class A254833 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A254833() {
    super(Mode.LENGTH, 6, Rule.DIVISIBLE, false, 2, 3, 5);
  }
}
