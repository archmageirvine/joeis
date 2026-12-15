package irvine.oeis.a258;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A258627
 * @author Gregory Morse
 */
public class A258627 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A258627() {
    super(Mode.ALPHABET, 5, Rule.DIVISIBLE, false, 2, 3, 5, 7);
  }
}
