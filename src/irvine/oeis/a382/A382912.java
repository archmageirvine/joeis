package irvine.oeis.a382;

import irvine.oeis.FilterPositionSequence;

/**
 * A382912 Numbers k such that row k of A305936 (a multiset whose multiplicities are the prime indices of k) has no permutation with all distinct run-lengths.
 * @author Gregory Morse
 */
public class A382912 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A382912() {
    super(1, 1, new A382773(), 0L);
  }
}
