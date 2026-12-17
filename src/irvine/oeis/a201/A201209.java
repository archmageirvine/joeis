package irvine.oeis.a201;

import irvine.oeis.RunningAverageGrid;
import irvine.oeis.RunningAverageGrid.Condition;
import irvine.oeis.triangle.ArraySelector;

/**
 * A201209 Number of n X n 0..3 arrays with every row and column running average nondecreasing rightwards and downwards.
 * @author Gregory Morse
 */
public class A201209 extends ArraySelector {

  /** Construct the sequence. */
  public A201209() {
    super(1, new RunningAverageGrid(1, 1, 1, 4, Condition.NONE), 1, n -> new int[] {n, n});
  }
}
