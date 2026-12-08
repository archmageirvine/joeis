package irvine.oeis.a319;

import irvine.oeis.SparseRationalProductSequence;

/**
 * A319668 Expansion of Product_{k&gt;=1} (1 - x^k - x^(2*k)).
 * @author Gregory Morse
 */
public class A319668 extends SparseRationalProductSequence {

  /** Construct the sequence. */
  public A319668() {
    super(0, new int[] {-1, -1}, new int[0]);
  }
}
