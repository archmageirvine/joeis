package irvine.oeis.a201;

import irvine.oeis.RunningAverageGrid;
import irvine.oeis.RunningAverageGrid.Condition;
import irvine.oeis.triangle.ArraySelector;

/**
 * A201340 Number of nX2 0..4 arrays with every row and column running average nondecreasing rightwards and downwards but some diagonal running average having a decrease.
 * @author Gregory Morse
 */
public class A201340 extends ArraySelector {

  /** Construct the sequence. */
  public A201340() {
    super(1, new RunningAverageGrid(1, 1, 1, 5, Condition.DECREASING_DIAGONAL), 1, n -> new int[] {n, 2});
  }
}
