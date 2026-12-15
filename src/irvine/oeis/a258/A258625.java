package irvine.oeis.a258;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A258625
 * @author Gregory Morse
 */
public class A258625 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A258625() {
    super(Mode.ALPHABET, 3, Rule.DIVISIBLE, false, 2, 3, 5, 7);
  }
}
