package irvine.oeis.a254;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A254831 Number of length 4 1..(n+1) arrays with every leading partial sum divisible by 2, 3 or 5.
 * @author Gregory Morse
 */
public class A254831 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A254831() {
    super(Mode.LENGTH, 4, Rule.DIVISIBLE, false, 2, 3, 5);
  }
}
