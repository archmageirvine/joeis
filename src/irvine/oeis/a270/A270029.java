package irvine.oeis.a270;

import irvine.oeis.LeastBaseWithDigitSequence;

/**
 * A270029 a(n) is the smallest b for which the base-b representation of n contains at least one 3 (or 0 if no such base exists).
 * @author Gregory Morse
 */
public class A270029 extends LeastBaseWithDigitSequence {

  /** Construct the sequence. */
  public A270029() {
    super(1, 3);
  }
}
