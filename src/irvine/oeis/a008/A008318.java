package irvine.oeis.a008;

import irvine.oeis.GreedyPairPowers;

/**
 * A008318 Smallest number strictly greater than previous one which is the sum of squares of two previous distinct terms (a(1)=1, a(2)=2).
 * @author Sean A. Irvine
 */
public class A008318 extends GreedyPairPowers {

  /** Construct the sequence. */
  public A008318() {
    super(2, false);
  }
}
