package irvine.oeis.a293;

import irvine.oeis.SparseRationalProductSequence;

/**
 * A293253 Expansion of Product_{k&gt;=1} (1 + x^k + x^(k^2)).
 * @author Gregory Morse
 */
public class A293253 extends SparseRationalProductSequence {

  /** Construct the sequence. */
  public A293253() {
    super(0,
      new Term[] {new Term(1, 0, 1), new Term(k -> (long) k * k, k -> 1)},
      new Term[0]);
  }
}
