package irvine.oeis.a293;

import irvine.oeis.SparseRationalProductSequence;

/**
 * A293182 Expansion of Product_{k&gt;=1} (1 + 2*x^k - x^(2*k)).
 * @author Gregory Morse
 */
public class A293182 extends SparseRationalProductSequence {

  /** Construct the sequence. */
  public A293182() {
    super(0, new int[] {2, -1}, new int[0]);
  }
}
