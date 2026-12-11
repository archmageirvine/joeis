package irvine.oeis.a372;

import irvine.oeis.base.MotzkinLevelTotals;

/**
 * A372033 The total number of levels visited by all Motzkin paths of length n.
 * @author Gregory Morse
 */
public class A372033 extends MotzkinLevelTotals {

  /** Construct the sequence. */
  public A372033() {
    super(Statistic.LEVELS);
  }
}
