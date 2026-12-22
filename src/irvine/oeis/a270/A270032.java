package irvine.oeis.a270;

import irvine.oeis.LeastBaseWithDigitSequence;

/**
 * A270032 a(n) is the smallest b for which the base-b representation of n contains at least one 6 (or 0 if no such base exists).
 * @author Gregory Morse
 */
public class A270032 extends LeastBaseWithDigitSequence {

  /** Construct the sequence. */
  public A270032() {
    super(1, 6);
  }
}
