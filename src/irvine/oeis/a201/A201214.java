package irvine.oeis.a201;

import irvine.oeis.array.RunningAverageRectangles;
import irvine.oeis.triangle.ArraySelector;

/**
 * A201214 Number of nX6 0..3 arrays with every row and column running average nondecreasing rightwards and downwards.
 * @author Gregory Morse
 */
public class A201214 extends ArraySelector {

  /** Construct the sequence. */
  public A201214() {
    super(1, new RunningAverageRectangles(4), 1, n -> new int[] {n, 6});
  }
}
