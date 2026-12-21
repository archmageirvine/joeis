package irvine.oeis.a270;

import irvine.oeis.LeastBaseWithDigitSequence;

/**
 * A270033 a(n) is the smallest b for which the base-b representation of n contains at least one 7 (or 0 if no such base exists).
 * @author Gregory Morse
 */
public class A270033 extends LeastBaseWithDigitSequence {

  /** Construct the sequence. */
  public A270033() {
    super(1, 7);
  }
}
