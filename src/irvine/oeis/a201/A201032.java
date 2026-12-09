package irvine.oeis.a201;

import irvine.oeis.RunningAverageGrid;
import irvine.oeis.RunningAverageGrid.Condition;
import irvine.oeis.triangle.ArraySelector;

/**
 * A201032 Number of n X 7 0..4 arrays with every row and column running average nondecreasing rightwards and downwards, and the number of instances of each value within one of each other.
 * @author Gregory Morse
 */
public class A201032 extends ArraySelector {

  /** Construct the sequence. */
  public A201032() {
    super(1, new RunningAverageGrid(1, 1, 1, 5, Condition.BALANCED), 1, n -> new int[] {n, 7});
  }
}
