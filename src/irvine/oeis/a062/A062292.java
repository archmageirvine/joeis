package irvine.oeis.a062;

import irvine.oeis.a000.A000578;
import irvine.oeis.recur.GreedyDistinctSums;

/**
 * A062292 A B_2 sequence: a(n) is the smallest cube such that the pairwise sums of {a(1)...a(n)} are all distinct.
 * @author Sean A. Irvine
 */
public class A062292 extends GreedyDistinctSums {

  /** Construct the sequence. */
  public A062292() {
    super(1, new A000578().skip(), true);
  }
}
