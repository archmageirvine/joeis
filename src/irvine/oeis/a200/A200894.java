package irvine.oeis.a200;

import irvine.oeis.RunningAverageGrid;
import irvine.oeis.RunningAverageGrid.Condition;
import irvine.oeis.triangle.ArraySelector;

/**
 * A200894 Number of n X n 0..5 arrays with every row and column running average nondecreasing rightwards and downwards, and the number of instances of each value within one of each other.
 * @author Gregory Morse
 */
public class A200894 extends ArraySelector {

  /** Construct the sequence. */
  public A200894() {
    super(1, new RunningAverageGrid(1, 1, 1, 6, Condition.BALANCED), 1, n -> new int[] {n, n});
  }
}
