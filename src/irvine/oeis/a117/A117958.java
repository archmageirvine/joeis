package irvine.oeis.a117;

import irvine.oeis.SparseRationalProductSequence;

/**
 * A117958 Number of partitions of n into odd parts, each part occurring an odd number of times.
 * @author Gregory Morse
 */
public class A117958 extends SparseRationalProductSequence {

  /** Construct the sequence. */
  public A117958() {
    super(0, new Term[] {new Term(2, -1, 1), new Term(4, -2, -1)}, new Term[] {new Term(4, -2, -1)});
  }
}
