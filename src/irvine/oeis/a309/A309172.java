package irvine.oeis.a309;

import irvine.oeis.SparseRationalProductSequence;

/**
 * A309172 Expansion of Product_{k&gt;=1} 1/(1 - (1 + x + x^2) * x^k).
 * @author Gregory Morse
 */
public class A309172 extends SparseRationalProductSequence {

  /** Construct the sequence. */
  public A309172() {
    super(0,
      new Term[0],
      new Term[] {new Term(1, 0, -1), new Term(1, 1, -1), new Term(1, 2, -1)});
  }
}
