package irvine.oeis.a201;

import irvine.oeis.RunningAverageGrid;
import irvine.oeis.RunningAverageGrid.Condition;
import irvine.oeis.triangle.ArraySelector;

/**
 * A201210 Number of nX2 0..3 arrays with every row and column running average nondecreasing rightwards and downwards.
 * @author Gregory Morse
 */
public class A201210 extends ArraySelector {

  /** Construct the sequence. */
  public A201210() {
    super(1, new RunningAverageGrid(1, 1, 1, 4, Condition.NONE), 1, n -> new int[] {n, 2});
  }
}
