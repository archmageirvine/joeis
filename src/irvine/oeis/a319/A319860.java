package irvine.oeis.a319;

import irvine.oeis.SparseRationalProductSequence;

/**
 * A319860 Expansion of Product_{k&gt;0} (1 - 2*k*x^(2*k))/(1 + (2*k-1)*x^(2*k-1)).
 * @author Gregory Morse
 */
public class A319860 extends SparseRationalProductSequence {

  /** Construct the sequence. */
  public A319860() {
    super(0,
      new Term[] {new Term(2, 0, -2, 0)},
      new Term[] {new Term(2, -1, 2, -1)});
  }
}
