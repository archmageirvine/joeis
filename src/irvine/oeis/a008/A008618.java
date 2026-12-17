package irvine.oeis.a008;

import irvine.oeis.recur.RestrictedPartitionSequence;

/**
 * A008618 Expansion of 1/((1-x^2)(1-x^9)).
 * @author Sean A. Irvine
 */
public class A008618 extends RestrictedPartitionSequence {

  /** Construct the sequence. */
  public A008618() {
    super(2, 9);
  }
}
