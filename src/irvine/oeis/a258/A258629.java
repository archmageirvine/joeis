package irvine.oeis.a258;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A258629
 * @author Gregory Morse
 */
public class A258629 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A258629() {
    super(Mode.ALPHABET, 7, Rule.DIVISIBLE, false, 2, 3, 5, 7);
  }
}
