package irvine.oeis.a200;

import irvine.oeis.RunningAverageGrid;
import irvine.oeis.RunningAverageGrid.Condition;
import irvine.oeis.triangle.ArraySelector;

/**
 * A200825 Number of n X 2 0..5 arrays with every row and column running average nondecreasing rightwards and downwards.
 * @author Gregory Morse
 */
public class A200825 extends ArraySelector {

  /** Construct the sequence. */
  public A200825() {
    super(1, new RunningAverageGrid(1, 1, 1, 6, Condition.NONE), 1, n -> new int[] {n, 2});
  }
}
