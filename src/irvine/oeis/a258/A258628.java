package irvine.oeis.a258;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A258628 Number of length n 1..(5+1) arrays with every leading partial sum divisible by 2, 3, 5 or 7.
 * @author Gregory Morse
 */
public class A258628 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A258628() {
    super(Mode.ALPHABET, 6, Rule.DIVISIBLE, false, 2, 3, 5, 7);
  }
}
