package irvine.oeis.a191;

import irvine.oeis.base.DyckPathRunTriangle;

/**
 * A191384 Triangle read by rows: T(n,k) is the number of dispersed Dyck paths of length n (i.e., Motzkin paths of length n with no (1,0) steps at positive heights) with k ascents of length 1. An ascent is a maximal sequence of consecutive (1,1)-steps.
 * @author Gregory Morse
 */
public class A191384 extends DyckPathRunTriangle {

  /** Construct the sequence. */
  public A191384() {
    super(Mode.DISPERSED, Statistic.UNIT_ASCENTS, n -> n / 2);
  }
}
