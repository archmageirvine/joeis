package irvine.oeis.a255;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A255711
 * @author Gregory Morse
 */
public class A255711 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A255711() {
    super(Mode.ALPHABET, 5, Rule.NONPRIME, true);
  }
}
