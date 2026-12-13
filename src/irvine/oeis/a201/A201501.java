package irvine.oeis.a201;

import irvine.oeis.RunningAverageGrid;
import irvine.oeis.RunningAverageGrid.Condition;
import irvine.oeis.triangle.ArraySelector;

/**
 * A201501 Number of n X 5 0..1 arrays with every row and column running average nondecreasing rightwards and downwards, and the number of instances of each value within one of each other.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A201501 extends ArraySelector {

  /** Construct the sequence. */
  public A201501() {
    super(1, new RunningAverageGrid(1, 1, 1, 2, Condition.BALANCED), 1, n -> new int[] {n, 5});
  }
}
