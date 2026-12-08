package irvine.oeis.a276;

import irvine.oeis.SparseRationalProductSequence;

/**
 * A276527 Expansion of Product_{k&gt;=1} 1 / (1 + x^k - x^(2*k)).
 * @author Gregory Morse
 */
public class A276527 extends SparseRationalProductSequence {

  /** Construct the sequence. */
  public A276527() {
    super(0, new int[0], new int[] {1, -1});
  }
}
