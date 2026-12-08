package irvine.oeis.a281;

import irvine.oeis.SparseRationalProductSequence;

/**
 * A281083 Expansion of Product_{k&gt;=0} (1 + x^(5*k*(k+1)/2+1)).
 * @author Gregory Morse
 */
public class A281083 extends SparseRationalProductSequence {

  /** Construct the sequence. */
  public A281083() {
    super(0, new Term[] {new Term(k -> 5L * (k - 1) * k / 2 + 1, k -> 1)}, new Term[0]);
  }
}
