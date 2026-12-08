package irvine.oeis.a327;

import irvine.oeis.SparseRationalProductSequence;

/**
 * A327720 Expansion of Product_{k&gt;=1} (1 + x^k/(1 + x^(2*k)/(1 + x^(3*k)/(1 + x^(4*k)/(1 + x^(5*k)))))).
 * @author Gregory Morse
 */
public class A327720 extends SparseRationalProductSequence {

  /** Construct the sequence. */
  public A327720() {
    super(0, new int[] {1, 1, 1, 2, 2, 2, 1, 1, 1}, new int[] {0, 1, 1, 1, 1, 1, 1, 1});
  }
}
