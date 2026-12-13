package irvine.oeis.a200;

import irvine.oeis.RunningAverageGrid;
import irvine.oeis.RunningAverageGrid.Condition;
import irvine.oeis.triangle.ArraySelector;

/**
 * A200968 Number of nX2 0..6 arrays with every row and column running average nondecreasing rightwards and downwards.
 * @author Gregory Morse
 */
public class A200968 extends ArraySelector {

  /** Construct the sequence. */
  public A200968() {
    super(1, new RunningAverageGrid(1, 1, 1, 7, Condition.NONE), 1, n -> new int[] {n, 2});
  }
}
