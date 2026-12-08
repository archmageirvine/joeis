package irvine.oeis.a336;

import irvine.oeis.SparseRationalProductSequence;

/**
 * A336990 Expansion of Product_{k&gt;=1} 1/(1 - x^k / (1 - k*x)).
 * @author Gregory Morse
 */
public class A336990 extends SparseRationalProductSequence {

  /** Construct the sequence. */
  public A336990() {
    super(0,
      new Term[] {new Term(0, 1, -1, 0)},
      new Term[] {new Term(0, 1, -1, 0), new Term(1, 0, -1)});
  }
}
