package irvine.oeis.a200;

import irvine.oeis.array.RunningAverageRectangles;
import irvine.oeis.triangle.ArraySelector;

/**
 * A200829 Number of nX6 0..5 arrays with every row and column running average nondecreasing rightwards and downwards.
 * @author Gregory Morse
 */
public class A200829 extends ArraySelector {

  /** Construct the sequence. */
  public A200829() {
    super(1, new RunningAverageRectangles(6), 1, n -> new int[] {n, 6});
  }
}
