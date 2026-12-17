package irvine.oeis.a200;

import irvine.oeis.array.RunningAverageRectangles;
import irvine.oeis.triangle.ArraySelector;

/**
 * A200971 Number of nX5 0..6 arrays with every row and column running average nondecreasing rightwards and downwards.
 * @author Gregory Morse
 */
public class A200971 extends ArraySelector {

  /** Construct the sequence. */
  public A200971() {
    super(1, new RunningAverageRectangles(7), 1, n -> new int[] {n, 5});
  }
}
