package irvine.oeis.a200;

import irvine.oeis.RunningAverageGrid;
import irvine.oeis.RunningAverageGrid.Condition;
import irvine.oeis.triangle.ArraySelector;

/**
 * A200708 Number of nX2 0..7 arrays with every row and column running average nondecreasing rightwards and downwards.
 * @author Gregory Morse
 */
public class A200708 extends ArraySelector {

  /** Construct the sequence. */
  public A200708() {
    super(1, new RunningAverageGrid(1, 1, 1, 8, Condition.NONE), 1, n -> new int[] {n, 2});
  }
}
