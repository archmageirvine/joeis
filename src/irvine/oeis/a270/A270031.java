package irvine.oeis.a270;

import irvine.oeis.LeastBaseWithDigitSequence;

/**
 * A270031 a(n) is the smallest b for which the base-b representation of n contains at least one 5 (or 0 if no such base exists).
 * @author Gregory Morse
 */
public class A270031 extends LeastBaseWithDigitSequence {

  /** Construct the sequence. */
  public A270031() {
    super(1, 5);
  }
}
