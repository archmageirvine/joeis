package irvine.oeis.a008;

import irvine.oeis.recur.RestrictedPartitionSequence;

/**
 * A008583 Molien series for Weyl group E_7.
 * @author Sean A. Irvine
 */
public class A008583 extends RestrictedPartitionSequence {

  /** Construct the sequence. */
  public A008583() {
    super(1, 3, 4, 5, 6, 7, 9);
  }
}
