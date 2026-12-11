package irvine.oeis.a051;

import irvine.oeis.base.MotzkinLevelTotals;

/**
 * A051485 Number of double nodes (exactly two nodes on that level) for all Motzkin paths of length n.
 * @author Gregory Morse
 */
public class A051485 extends MotzkinLevelTotals {

  /** Construct the sequence. */
  public A051485() {
    super(Statistic.DOUBLE_VISITS);
  }
}
