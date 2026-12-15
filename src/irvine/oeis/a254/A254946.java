package irvine.oeis.a254;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A254946
 * @author Gregory Morse
 */
public class A254946 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A254946() {
    super(Mode.ALPHABET, 8, Rule.DIVISIBLE, false, 2, 3, 5, 7, 11);
  }
}
