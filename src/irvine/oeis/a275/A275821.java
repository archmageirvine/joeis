package irvine.oeis.a275;

import irvine.oeis.SparseRationalProductSequence;

/**
 * A275821 Expansion of Product_{k&gt;=1} (1 + x^(2*k) - x^(3*k)).
 * @author Gregory Morse
 */
public class A275821 extends SparseRationalProductSequence {

  /** Construct the sequence. */
  public A275821() {
    super(0, new int[] {0, 1, -1}, new int[0]);
  }
}
