package irvine.oeis.a200;

import irvine.oeis.RunningAverageGrid;
import irvine.oeis.RunningAverageGrid.Condition;
import irvine.oeis.triangle.ArraySelector;

/**
 * A200896 Number of nX2 0..5 arrays with every row and column running average nondecreasing rightwards and downwards, and the number of instances of each value within one of each other.
 * @author Gregory Morse
 */
public class A200896 extends ArraySelector {

  /** Construct the sequence. */
  public A200896() {
    super(1, new RunningAverageGrid(1, 1, 1, 6, Condition.BALANCED), 1, n -> new int[] {n, 2});
  }
}
