package irvine.oeis.a200;

import irvine.oeis.RunningAverageGrid;
import irvine.oeis.RunningAverageGrid.Condition;
import irvine.oeis.triangle.ArraySelector;

/**
 * A200851 Number of n X n 0..4 arrays with every row and column running average nondecreasing rightwards and downwards.
 * @author Gregory Morse
 */
public class A200851 extends ArraySelector {

  /** Construct the sequence. */
  public A200851() {
    super(1, new RunningAverageGrid(1, 1, 1, 5, Condition.NONE), 1, n -> new int[] {n, n});
  }
}
