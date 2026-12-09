package irvine.oeis.a201;

import irvine.oeis.RunningAverageGrid;
import irvine.oeis.RunningAverageGrid.Condition;
import irvine.oeis.triangle.ArraySelector;

/**
 * A201229 Number of nX2 0..3 arrays with every row and column running average nondecreasing rightwards and downwards, and the number of instances of each value within one of each other.
 * @author Gregory Morse
 */
public class A201229 extends ArraySelector {

  /** Construct the sequence. */
  public A201229() {
    super(1, new RunningAverageGrid(1, 1, 1, 4, Condition.BALANCED), 1, n -> new int[] {n, 2});
  }
}
