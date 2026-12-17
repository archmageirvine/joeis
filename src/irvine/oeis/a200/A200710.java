package irvine.oeis.a200;

import irvine.oeis.array.RunningAverageRectangles;
import irvine.oeis.triangle.ArraySelector;

/**
 * A200710 Number of n X 4 0..7 arrays with every row and column running average nondecreasing rightwards and downwards.
 * @author Gregory Morse
 */
public class A200710 extends ArraySelector {

  /** Construct the sequence. */
  public A200710() {
    super(1, new RunningAverageRectangles(8), 1, n -> new int[] {n, 4});
  }
}
