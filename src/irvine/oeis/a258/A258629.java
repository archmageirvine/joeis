package irvine.oeis.a258;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A258629 Number of length n 1..(6+1) arrays with every leading partial sum divisible by 2, 3, 5 or 7.
 * @author Gregory Morse
 */
public class A258629 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A258629() {
    super(Mode.ALPHABET, 7, Rule.DIVISIBLE, false, 2, 3, 5, 7);
  }
}
