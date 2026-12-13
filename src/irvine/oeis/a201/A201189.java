package irvine.oeis.a201;

import irvine.oeis.RunningAverageGrid;
import irvine.oeis.RunningAverageGrid.Condition;
import irvine.oeis.triangle.ArraySelector;

/**
 * A201189 Number of nX2 0..2 arrays with every row and column running average nondecreasing rightwards and downwards but some diagonal running average having a decrease.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A201189 extends ArraySelector {

  /** Construct the sequence. */
  public A201189() {
    super(1, new RunningAverageGrid(1, 1, 1, 3, Condition.DECREASING_DIAGONAL), 1, n -> new int[] {n, 2});
  }
}
