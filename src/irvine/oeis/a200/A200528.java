package irvine.oeis.a200;

import irvine.oeis.RunningAverageGrid;
import irvine.oeis.RunningAverageGrid.Condition;
import irvine.oeis.triangle.ArraySelector;

/**
 * A200528 Number of n X 2 0..2 arrays with every row and column running average nondecreasing rightwards and downwards.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A200528 extends ArraySelector {

  /** Construct the sequence. */
  public A200528() {
    super(1, new RunningAverageGrid(1, 1, 1, 3, Condition.NONE), 1, n -> new int[] {n, 2});
  }
}
