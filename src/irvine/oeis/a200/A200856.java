package irvine.oeis.a200;

import irvine.oeis.array.RunningAverageRectangles;
import irvine.oeis.triangle.ArraySelector;

/**
 * A200856 Number of nX6 0..4 arrays with every row and column running average nondecreasing rightwards and downwards.
 * @author Gregory Morse
 */
public class A200856 extends ArraySelector {

  /** Construct the sequence. */
  public A200856() {
    super(1, new RunningAverageRectangles(5), 1, n -> new int[] {n, 6});
  }
}
