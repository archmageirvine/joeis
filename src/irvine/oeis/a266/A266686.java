package irvine.oeis.a266;

import irvine.oeis.SparseRationalProductSequence;

/**
 * A266686 Expansion of Product_{k&gt;=1} (1 + x^k - x^(3*k)).
 * @author Gregory Morse
 */
public class A266686 extends SparseRationalProductSequence {

  /** Construct the sequence. */
  public A266686() {
    super(0, new int[] {1, 0, -1}, new int[0]);
  }
}
