package irvine.oeis.a293;

import irvine.oeis.SparseRationalProductSequence;

/**
 * A293254 Expansion of Product_{k&gt;=1} (1 + x^k - x^(k^2)).
 * @author Gregory Morse
 */
public class A293254 extends SparseRationalProductSequence {

  /** Construct the sequence. */
  public A293254() {
    super(0,
      new Term[] {new Term(1, 0, 1), new Term(k -> (long) k * k, k -> -1)},
      new Term[0]);
  }
}
