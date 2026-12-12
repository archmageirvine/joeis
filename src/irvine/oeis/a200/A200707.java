package irvine.oeis.a200;

import irvine.oeis.RunningAverageGrid;
import irvine.oeis.RunningAverageGrid.Condition;
import irvine.oeis.triangle.ArraySelector;

/**
 * A200707
 * @author Gregory Morse
 */
public class A200707 extends ArraySelector {

  /** Construct the sequence. */
  public A200707() {
    super(1, new RunningAverageGrid(1, 1, 1, 8, Condition.NONE), 1, n -> new int[] {n, 1});
  }
}
