package irvine.oeis.a200;

import irvine.oeis.RunningAverageGrid;
import irvine.oeis.RunningAverageGrid.Condition;
import irvine.oeis.triangle.ArraySelector;

/**
 * A200931 Number of nX2 0..6 arrays with every row and column running average nondecreasing rightwards and downwards, and the number of instances of each value within one of each other.
 * @author Gregory Morse
 */
public class A200931 extends ArraySelector {

  /** Construct the sequence. */
  public A200931() {
    super(1, new RunningAverageGrid(1, 1, 1, 7, Condition.BALANCED), 1, n -> new int[] {n, 2});
  }
}
