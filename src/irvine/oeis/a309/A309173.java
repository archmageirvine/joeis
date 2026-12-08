package irvine.oeis.a309;

import irvine.oeis.SparseRationalProductSequence;

/**
 * A309173 Expansion of Product_{k&gt;=1} (1 + (1 + x + x^2) * x^k).
 * @author Gregory Morse
 */
public class A309173 extends SparseRationalProductSequence {

  /** Construct the sequence. */
  public A309173() {
    super(0,
      new Term[] {new Term(1, 0, 1), new Term(1, 1, 1), new Term(1, 2, 1)},
      new Term[0]);
  }
}
