package irvine.oeis.a008;

import irvine.oeis.recur.RestrictedPartitionSequence;

/**
 * A008617 Expansion of 1/((1-x^2)(1-x^7)).
 * @author Sean A. Irvine
 */
public class A008617 extends RestrictedPartitionSequence {

  /** Construct the sequence. */
  public A008617() {
    super(2, 7);
  }
}
