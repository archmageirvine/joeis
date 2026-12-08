package irvine.oeis.a336;

import irvine.oeis.SparseRationalProductSequence;

/**
 * A336977 Expansion of Product_{k&gt;=1} (1 - x^k * (k + x)).
 * @author Gregory Morse
 */
public class A336977 extends SparseRationalProductSequence {

  /** Construct the sequence. */
  public A336977() {
    super(0,
      new Term[] {new Term(1, 0, -1, 0), new Term(1, 1, -1)},
      new Term[0]);
  }
}
