package irvine.oeis.a345;

import irvine.oeis.SparseRationalProductSequence;

/**
 * A345729 Expansion of Product_{k&gt;=1} (1 + x^k + x^(k+2)).
 * @author Gregory Morse
 */
public class A345729 extends SparseRationalProductSequence {

  /** Construct the sequence. */
  public A345729() {
    super(0,
      new Term[] {new Term(1, 0, 1), new Term(1, 2, 1)},
      new Term[0]);
  }
}
