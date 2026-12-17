package irvine.oeis.a200;

import irvine.oeis.array.RunningAverageRectangles;
import irvine.oeis.triangle.ArraySelector;

/**
 * A200973 Number of nX7 0..6 arrays with every row and column running average nondecreasing rightwards and downwards.
 * @author Gregory Morse
 */
public class A200973 extends ArraySelector {

  /** Construct the sequence. */
  public A200973() {
    super(1, new RunningAverageRectangles(7), 1, n -> new int[] {n, 7});
  }
}
