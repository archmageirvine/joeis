package irvine.oeis.a281;

import irvine.oeis.SparseRationalProductSequence;

/**
 * A281082 Expansion of Product_{k&gt;=0} (1 + x^(2*k*(k+1)+1)).
 * @author Gregory Morse
 */
public class A281082 extends SparseRationalProductSequence {

  /** Construct the sequence. */
  public A281082() {
    super(0, new Term[] {new Term(k -> 2L * (k - 1) * k + 1, k -> 1)}, new Term[0]);
  }
}
