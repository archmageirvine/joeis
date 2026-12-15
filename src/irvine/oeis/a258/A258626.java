package irvine.oeis.a258;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A258626
 * @author Gregory Morse
 */
public class A258626 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A258626() {
    super(Mode.ALPHABET, 4, Rule.DIVISIBLE, false, 2, 3, 5, 7);
  }
}
