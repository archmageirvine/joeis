package irvine.oeis.a008;

import irvine.oeis.recur.RestrictedPartitionSequence;

/**
 * A008616 Expansion of 1/((1-x^2)(1-x^5)).
 * @author Sean A. Irvine
 */
public class A008616 extends RestrictedPartitionSequence {

  /** Construct the sequence. */
  public A008616() {
    super(2, 5);
  }
}
