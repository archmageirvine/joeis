package irvine.oeis.a254;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A254945
 * @author Gregory Morse
 */
public class A254945 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A254945() {
    super(Mode.ALPHABET, 7, Rule.DIVISIBLE, false, 2, 3, 5, 7, 11);
  }
}
