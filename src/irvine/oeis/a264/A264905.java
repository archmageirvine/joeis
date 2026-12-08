package irvine.oeis.a264;

import irvine.oeis.SparseRationalProductSequence;

/**
 * A264905 Expansion of Product_{k&gt;=1} (1 + x^k + x^(3*k)).
 * @author Gregory Morse
 */
public class A264905 extends SparseRationalProductSequence {

  /** Construct the sequence. */
  public A264905() {
    super(0, new int[] {1, 0, 1}, new int[0]);
  }
}
