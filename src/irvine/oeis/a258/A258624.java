package irvine.oeis.a258;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A258624
 * @author Gregory Morse
 */
public class A258624 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A258624() {
    super(Mode.ALPHABET, 2, Rule.DIVISIBLE, false, 2, 3, 5, 7);
  }
}
