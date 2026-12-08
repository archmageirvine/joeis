package irvine.oeis.a280;

import irvine.oeis.SparseRationalProductSequence;

/**
 * A280951 Expansion of Product_{k&gt;=0} 1/(1 - x^(2*k*(k+1)+1)).
 * @author Gregory Morse
 */
public class A280951 extends SparseRationalProductSequence {

  /** Construct the sequence. */
  public A280951() {
    super(0, new Term[0], new Term[] {new Term(k -> 2L * (k - 1) * k + 1, k -> -1)});
  }
}
