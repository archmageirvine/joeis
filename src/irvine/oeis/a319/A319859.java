package irvine.oeis.a319;

import irvine.oeis.SparseRationalProductSequence;

/**
 * A319859 Expansion of Product_{k&gt;0} (1 + (2*k-1)*x^(2*k-1))/(1 - 2*k*x^(2*k)).
 * @author Gregory Morse
 */
public class A319859 extends SparseRationalProductSequence {

  /** Construct the sequence. */
  public A319859() {
    super(0,
      new Term[] {new Term(2, -1, 2, -1)},
      new Term[] {new Term(2, 0, -2, 0)});
  }
}
