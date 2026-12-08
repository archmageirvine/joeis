package irvine.oeis.a346;

import irvine.oeis.SparseRationalProductSequence;

/**
 * A346679 Expansion of Product_{k&gt;=1} (1 + x^k*(1+x)) / (1 - x^k*(1+x)).
 * @author Gregory Morse
 */
public class A346679 extends SparseRationalProductSequence {

  /** Construct the sequence. */
  public A346679() {
    super(0,
      new Term[] {new Term(1, 0, 1), new Term(1, 1, 1)},
      new Term[] {new Term(1, 0, -1), new Term(1, 1, -1)});
  }
}
