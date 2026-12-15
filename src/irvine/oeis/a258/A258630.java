package irvine.oeis.a258;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A258630
 * @author Gregory Morse
 */
public class A258630 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A258630() {
    super(Mode.ALPHABET, 8, Rule.DIVISIBLE, false, 2, 3, 5, 7);
  }
}
