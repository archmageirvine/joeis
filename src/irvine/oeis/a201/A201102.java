package irvine.oeis.a201;

import irvine.oeis.RunningAverageGrid;
import irvine.oeis.RunningAverageGrid.Condition;
import irvine.oeis.triangle.ArraySelector;

/**
 * A201102
 * @author Gregory Morse
 */
public class A201102 extends ArraySelector {

  /** Construct the sequence. */
  public A201102() {
    super(1, new RunningAverageGrid(1, 1, 1, 8, Condition.BALANCED), 1, n -> new int[] {n, 2});
  }
}
