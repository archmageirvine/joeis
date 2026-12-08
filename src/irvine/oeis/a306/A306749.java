package irvine.oeis.a306;

import irvine.oeis.SparseRationalProductSequence;

/**
 * A306749 Expansion of Product_{k&gt;=1} 1/(1 - x^k * (1 - x)).
 * @author Gregory Morse
 */
public class A306749 extends SparseRationalProductSequence {

  /** Construct the sequence. */
  public A306749() {
    super(0,
      new Term[0],
      new Term[] {new Term(1, 0, -1), new Term(1, 1, 1)});
  }
}
