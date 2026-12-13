package irvine.oeis.a201;

import irvine.oeis.RunningAverageGrid;
import irvine.oeis.RunningAverageGrid.Condition;
import irvine.oeis.triangle.ArraySelector;

/**
 * A201830 Number of nX2 0..3 arrays with every diagonal, row and column running average nondecreasing rightwards and downwards and diagonally.
 * @author Gregory Morse
 */
public class A201830 extends ArraySelector {

  /** Construct the sequence. */
  public A201830() {
    super(1, new RunningAverageGrid(1, 1, 1, 4, Condition.DIAGONALS), 1, n -> new int[] {n, 2});
  }
}
