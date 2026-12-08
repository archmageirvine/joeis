package irvine.oeis.a266;

import irvine.oeis.SparseRationalProductSequence;

/**
 * A266649 Expansion of Product_{k&gt;=1} 1 - x^(3*k)/(1-x^k).
 * @author Gregory Morse
 */
public class A266649 extends SparseRationalProductSequence {

  /** Construct the sequence. */
  public A266649() {
    super(0, new int[] {-1, 0, -1}, new int[] {-1});
  }
}
