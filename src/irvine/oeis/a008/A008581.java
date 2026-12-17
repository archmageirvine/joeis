package irvine.oeis.a008;

import irvine.oeis.recur.RestrictedPartitionSequence;

/**
 * A008581 Molien series for 6-dimensional complex reflection group 4.U_4 (3) of order 2^9 .3^7 .5.7.
 * @author Sean A. Irvine
 */
public class A008581 extends RestrictedPartitionSequence {

  /** Construct the sequence. */
  public A008581() {
    super(1, 2, 3, 4, 5, 7);
  }
}
