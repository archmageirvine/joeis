package irvine.oeis.a200;

import irvine.oeis.array.RunningAverageRectangles;
import irvine.oeis.triangle.ArraySelector;

/**
 * A200855 Number of nX5 0..4 arrays with every row and column running average nondecreasing rightwards and downwards.
 * @author Gregory Morse
 */
public class A200855 extends ArraySelector {

  /** Construct the sequence. */
  public A200855() {
    super(1, new RunningAverageRectangles(5), 1, n -> new int[] {n, 5});
  }
}
