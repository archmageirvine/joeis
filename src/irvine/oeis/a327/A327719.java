package irvine.oeis.a327;

import irvine.oeis.SparseRationalProductSequence;

/**
 * A327719 Expansion of Product_{k&gt;=1} (1 + x^k/(1 + x^(2*k)/(1 + x^(3*k)/(1 + x^(4*k))))).
 * @author Gregory Morse
 */
public class A327719 extends SparseRationalProductSequence {

  /** Construct the sequence. */
  public A327719() {
    super(0, new int[] {1, 1, 1, 2, 1, 1}, new int[] {0, 1, 1, 1, 0, 1});
  }
}
