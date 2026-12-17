package irvine.oeis.a008;

import irvine.oeis.recur.RestrictedPartitionSequence;

/**
 * A008622 Expansion of 1/((1-x^4)*(1-x^6)*(1-x^7)).
 * @author Sean A. Irvine
 */
public class A008622 extends RestrictedPartitionSequence {

  /** Construct the sequence. */
  public A008622() {
    super(4, 6, 7);
  }
}
