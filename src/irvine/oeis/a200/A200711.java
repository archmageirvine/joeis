package irvine.oeis.a200;

import irvine.oeis.array.RunningAverageRectangles;
import irvine.oeis.triangle.ArraySelector;

/**
 * A200711 Number of nX5 0..7 arrays with every row and column running average nondecreasing rightwards and downwards.
 * @author Gregory Morse
 */
public class A200711 extends ArraySelector {

  /** Construct the sequence. */
  public A200711() {
    super(1, new RunningAverageRectangles(8), 1, n -> new int[] {n, 5});
  }
}
