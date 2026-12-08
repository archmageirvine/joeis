package irvine.oeis.a276;

import irvine.oeis.SparseRationalProductSequence;

/**
 * A276519 Expansion of Product_{k&gt;=1} 1/(1 - x^(2*k) - x^(3*k)).
 * @author Gregory Morse
 */
public class A276519 extends SparseRationalProductSequence {

  /** Construct the sequence. */
  public A276519() {
    super(0, new int[0], new int[] {0, -1, -1});
  }
}
