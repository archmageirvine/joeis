package irvine.oeis.a327;

import irvine.oeis.SparseRationalProductSequence;

/**
 * A327684 Expansion of Product_{k&gt;0} (1 + x^k/(1 + x^k/(1 + x^k))).
 * @author Gregory Morse
 */
public class A327684 extends SparseRationalProductSequence {

  /** Construct the sequence. */
  public A327684() {
    super(0, new int[] {3, 1}, new int[] {2});
  }
}
