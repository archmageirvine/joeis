package irvine.oeis.a293;

import irvine.oeis.SparseRationalProductSequence;

/**
 * A293304 Expansion of Product_{k&gt;=1} (1 + x^(2*k-1) + 2*x^(4*k-2)).
 * @author Gregory Morse
 */
public class A293304 extends SparseRationalProductSequence {

  /** Construct the sequence. */
  public A293304() {
    super(0,
      new Term[] {new Term(2, -1, 1), new Term(4, -2, 2)},
      new Term[0]);
  }
}
