package irvine.oeis.a254;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A254942
 * @author Gregory Morse
 */
public class A254942 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A254942() {
    super(Mode.ALPHABET, 4, Rule.DIVISIBLE, false, 2, 3, 5, 7, 11);
  }
}
