package irvine.oeis.a382;

import irvine.oeis.FilterPositionSequence;

/**
 * A382914 Numbers k such that it is not possible to permute a multiset whose multiplicities are the prime indices of k so that the run-lengths are all equal.
 * @author Gregory Morse
 */
public class A382914 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A382914() {
    super(1, 1, new A382858(), 0);
  }
}
