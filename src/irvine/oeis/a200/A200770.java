package irvine.oeis.a200;

import irvine.oeis.RunningAverageGrid;
import irvine.oeis.RunningAverageGrid.Condition;
import irvine.oeis.triangle.ArraySelector;

/**
 * A200770 Number of nX1 0..2 arrays with every row and column running average nondecreasing rightwards and downwards, and the number of instances of each value within one of each other.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A200770 extends ArraySelector {

  /** Construct the sequence. */
  public A200770() {
    super(1, new RunningAverageGrid(1, 1, 1, 3, Condition.BALANCED), 1, n -> new int[] {n, 1});
  }
}
