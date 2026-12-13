package irvine.oeis.a200;

import irvine.oeis.RunningAverageGrid;
import irvine.oeis.RunningAverageGrid.Condition;
import irvine.oeis.triangle.ArraySelector;

/**
 * A200706 Number of n X n 0..7 arrays with every row and column running average nondecreasing rightwards and downwards.
 * @author Gregory Morse
 */
public class A200706 extends ArraySelector {

  /** Construct the sequence. */
  public A200706() {
    super(1, new RunningAverageGrid(1, 1, 1, 8, Condition.NONE), 1, n -> new int[] {n, n});
  }
}
