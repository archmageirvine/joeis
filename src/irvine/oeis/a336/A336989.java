package irvine.oeis.a336;

import irvine.oeis.SparseRationalProductSequence;

/**
 * A336989 Expansion of Product_{k&gt;=1} (1 + x^k / (1 - k*x)).
 * @author Gregory Morse
 */
public class A336989 extends SparseRationalProductSequence {

  /** Construct the sequence. */
  public A336989() {
    super(0,
      new Term[] {new Term(0, 1, -1, 0), new Term(1, 0, 1)},
      new Term[] {new Term(0, 1, -1, 0)});
  }
}
