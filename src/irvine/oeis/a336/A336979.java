package irvine.oeis.a336;

import irvine.oeis.SparseRationalProductSequence;

/**
 * A336979 Expansion of Product_{k&gt;=1} (1 + x^k * (k + x)).
 * @author Gregory Morse
 */
public class A336979 extends SparseRationalProductSequence {

  /** Construct the sequence. */
  public A336979() {
    super(0,
      new Term[] {new Term(1, 0, 1, 0), new Term(1, 1, 1)},
      new Term[0]);
  }
}
