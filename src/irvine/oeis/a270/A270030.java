package irvine.oeis.a270;

import irvine.oeis.LeastBaseWithDigitSequence;

/**
 * A270030 a(n) is the smallest b for which the base-b representation of n contains at least one 4 (or 0 if no such base exists).
 * @author Gregory Morse
 */
public class A270030 extends LeastBaseWithDigitSequence {

  /** Construct the sequence. */
  public A270030() {
    super(1, 4);
  }
}
