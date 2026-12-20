package irvine.oeis.a062;

import irvine.oeis.a000.A000040;
import irvine.oeis.recur.GreedyDistinctSums;

/**
 * A062294 A B_2 sequence: a(n) is the smallest prime such that the pairwise sums of distinct elements are all distinct.
 * @author Sean A. Irvine
 */
public class A062294 extends GreedyDistinctSums {

  /** Construct the sequence. */
  public A062294() {
    super(1, new A000040(), false);
  }
}
