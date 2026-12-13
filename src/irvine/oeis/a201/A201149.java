package irvine.oeis.a201;

import irvine.oeis.RunningAverageGrid;
import irvine.oeis.RunningAverageGrid.Condition;
import irvine.oeis.triangle.ArraySelector;

/**
 * A201149 Number of nX2 0..2 arrays with every diagonal, row and column running average nondecreasing rightwards and downwards and diagonally.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A201149 extends ArraySelector {

  /** Construct the sequence. */
  public A201149() {
    super(1, new RunningAverageGrid(1, 1, 1, 3, Condition.DIAGONALS), 1, n -> new int[] {n, 2});
  }
}
