package irvine.oeis.a062;

import irvine.oeis.a000.A000290;
import irvine.oeis.recur.GreedyDistinctSums;

/**
 * A062295 A B_2 sequence: a(n) is the smallest square such that pairwise sums of not necessarily distinct elements are all distinct.
 * @author Sean A. Irvine
 */
public class A062295 extends GreedyDistinctSums {

  /** Construct the sequence. */
  public A062295() {
    super(1, new A000290().skip(), true);
  }
}
