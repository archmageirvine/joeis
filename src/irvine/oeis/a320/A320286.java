package irvine.oeis.a320;

import irvine.oeis.SparseRationalProductSequence;

/**
 * A320286 Expansion of Product_{k&gt;=1} 1/(1 - x^k - x^(2*k) - x^(3*k)).
 * @author Gregory Morse
 */
public class A320286 extends SparseRationalProductSequence {

  /** Construct the sequence. */
  public A320286() {
    super(0, new int[0], new int[] {-1, -1, -1});
  }
}
