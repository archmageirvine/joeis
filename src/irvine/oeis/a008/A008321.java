package irvine.oeis.a008;

import irvine.oeis.GreedySubsetPowers;

/**
 * A008321 Smallest number that is not the sum of squares of distinct earlier terms.
 * @author Sean A. Irvine
 */
public class A008321 extends GreedySubsetPowers {

  /** Construct the sequence. */
  public A008321() {
    super(1, 2, true);
  }
}
