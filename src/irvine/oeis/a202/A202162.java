package irvine.oeis.a202;

import irvine.oeis.RunningAverageGrid;
import irvine.oeis.RunningAverageGrid.Condition;
import irvine.oeis.triangle.ArraySelector;

/**
 * A202162
 * @author Gregory Morse
 */
public class A202162 extends ArraySelector {

  /** Construct the sequence. */
  public A202162() {
    super(1, new RunningAverageGrid(1, 1, 1, 4, Condition.DECREASING_DIAGONAL), 1, n -> new int[] {n, 2});
  }
}
