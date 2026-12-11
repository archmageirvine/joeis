package irvine.oeis.a191;

import irvine.oeis.base.MotzkinLevelTotals;

/**
 * A191315 Sum of the heights of all dispersed Dyck paths of length n (i.e., of Motzkin paths of length n with no (1,0) steps at positive heights).
 * @author Gregory Morse
 */
public class A191315 extends MotzkinLevelTotals {

  /** Construct the sequence. */
  public A191315() {
    super(Statistic.DISPERSED_HEIGHT);
  }
}
