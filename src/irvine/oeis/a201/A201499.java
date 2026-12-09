package irvine.oeis.a201;

import irvine.oeis.RunningAverageGrid;
import irvine.oeis.RunningAverageGrid.Condition;
import irvine.oeis.triangle.ArraySelector;

/**
 * A201499 Number of n X n 0..1 arrays with every row and column running average nondecreasing rightwards and downwards, and the number of instances of each value within one of each other.
 * @author Gregory Morse
 */
public class A201499 extends ArraySelector {

  /** Construct the sequence. */
  public A201499() {
    super(1, new RunningAverageGrid(1, 1, 1, 2, Condition.BALANCED), 1, n -> new int[] {n, n});
  }
}
