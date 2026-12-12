package irvine.oeis.a201;

import irvine.oeis.RunningAverageGrid;
import irvine.oeis.RunningAverageGrid.Condition;
import irvine.oeis.triangle.ArraySelector;

/**
 * A201501
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A201501 extends ArraySelector {

  /** Construct the sequence. */
  public A201501() {
    super(1, new RunningAverageGrid(1, 1, 1, 2, Condition.BALANCED), 1, n -> new int[] {n, 5});
  }
}
