package irvine.oeis.a010;

import irvine.oeis.a001.A001477;
import irvine.oeis.recur.GreedyDistinctSums;

/**
 * A010672 A B_2 sequence: a(n) = least value such that the sequence increases and pairwise sums of distinct terms are all distinct.
 * @author Sean A. Irvine
 */
public class A010672 extends GreedyDistinctSums {

  /** Construct the sequence. */
  public A010672() {
    super(0, new A001477(), false);
  }
}
