package irvine.oeis.a008;

import irvine.oeis.recur.RestrictedPartitionSequence;

/**
 * A008582 Molien series for Weyl group E_8.
 * @author Sean A. Irvine
 */
public class A008582 extends RestrictedPartitionSequence {

  /** Construct the sequence. */
  public A008582() {
    super(1, 4, 6, 7, 9, 10, 12, 15);
  }
}
