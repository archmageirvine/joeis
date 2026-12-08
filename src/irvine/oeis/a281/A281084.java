package irvine.oeis.a281;

import irvine.oeis.SparseRationalProductSequence;

/**
 * A281084 Expansion of Product_{k&gt;=0} (1 + x^(3*k*(k+1)+1)).
 * @author Gregory Morse
 */
public class A281084 extends SparseRationalProductSequence {

  /** Construct the sequence. */
  public A281084() {
    super(0, new Term[] {new Term(k -> 3L * (k - 1) * k + 1, k -> 1)}, new Term[0]);
  }
}
