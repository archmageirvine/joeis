package irvine.oeis.a200;

import irvine.oeis.RunningAverageGrid;
import irvine.oeis.RunningAverageGrid.Condition;
import irvine.oeis.triangle.ArraySelector;

/**
 * A200851
 * @author Gregory Morse
 */
public class A200851 extends ArraySelector {

  /** Construct the sequence. */
  public A200851() {
    super(1, new RunningAverageGrid(1, 1, 1, 5, Condition.NONE), 1, n -> new int[] {n, n});
  }
}
