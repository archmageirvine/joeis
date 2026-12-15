package irvine.oeis.a254;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A254538
 * @author Gregory Morse
 */
public class A254538 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A254538() {
    super(Mode.ALPHABET, 9, Rule.NONPRIME, false);
  }
}
