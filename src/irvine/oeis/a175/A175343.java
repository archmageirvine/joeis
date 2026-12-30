package irvine.oeis.a175;

import irvine.oeis.recur.GreedyAdjacentSequence;

/**
 * A175343 a(1)=1. a(n) = the smallest positive integer not yet occurring in the sequence such that (binary a(n)) OR (binary a(n-1)) is 2^k -1 for some k &gt;=1.
 * @author Gregory Morse
 */
public class A175343 extends GreedyAdjacentSequence {

  /** Construct the sequence. */
  public A175343() {
    super(2);
  }

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    return ((last | k) & ((last | k) + 1)) == 0;
  }
}
