package irvine.oeis.a254;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A254216
 * @author Gregory Morse
 */
public class A254216 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A254216() {
    super(Mode.ALPHABET, 8, Rule.BOTH, true);
  }
}
