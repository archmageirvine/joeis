package irvine.oeis.a263;

import irvine.oeis.SparseRationalProductSequence;

/**
 * A263401 Expansion of Product_{k&gt;=1} (1 + x^k - x^(2*k)).
 * @author Gregory Morse
 */
public class A263401 extends SparseRationalProductSequence {

  /** Construct the sequence. */
  public A263401() {
    super(0, new int[] {1, -1}, new int[0]);
  }
}
