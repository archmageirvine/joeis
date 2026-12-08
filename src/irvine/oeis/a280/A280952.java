package irvine.oeis.a280;

import irvine.oeis.SparseRationalProductSequence;

/**
 * A280952 Expansion of Product_{k&gt;=0} 1/(1 - x^(5*k*(k+1)/2+1)).
 * @author Gregory Morse
 */
public class A280952 extends SparseRationalProductSequence {

  /** Construct the sequence. */
  public A280952() {
    super(0, new Term[0], new Term[] {new Term(k -> 5L * (k - 1) * k / 2 + 1, k -> -1)});
  }
}
