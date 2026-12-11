package irvine.oeis.a088;

import irvine.oeis.base.MotzkinLevelTotals;

/**
 * A088457 Number of single nodes (exactly one node on that level) for all Motzkin paths of length n.
 * @author Gregory Morse
 */
public class A088457 extends MotzkinLevelTotals {

  /** Construct the sequence. */
  public A088457() {
    super(Statistic.SINGLE_VISITS);
  }
}
