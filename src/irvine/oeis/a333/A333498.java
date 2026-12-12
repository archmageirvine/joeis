package irvine.oeis.a333;

import irvine.oeis.base.MotzkinLevelTotals;

/**
 * A333498 Sum of the heights of all Motzkin paths of length n.
 * @author Gregory Morse
 */
public class A333498 extends MotzkinLevelTotals {

  /** Construct the sequence. */
  public A333498() {
    super(Statistic.HEIGHT);
  }
}
