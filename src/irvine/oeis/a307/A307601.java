package irvine.oeis.a307;

import irvine.oeis.SparseRationalProductSequence;

/**
 * A307601 Expansion of Product_{k&gt;=1} (1 - x^k/(1 + x)).
 * @author Gregory Morse
 */
public class A307601 extends SparseRationalProductSequence {

  /** Construct the sequence. */
  public A307601() {
    super(0,
      new Term[] {new Term(0, 1, 1), new Term(1, 0, -1)},
      new Term[] {new Term(0, 1, 1)});
  }
}
