package irvine.oeis.a200;

import irvine.oeis.array.RunningAverageRectangles;
import irvine.oeis.triangle.ArraySelector;

/**
 * A200824 Number of n X n 0..5 arrays with every row and column running average nondecreasing rightwards and downwards.
 * @author Gregory Morse
 */
public class A200824 extends ArraySelector {

  /** Construct the sequence. */
  public A200824() {
    super(1, new RunningAverageRectangles(6), 1, n -> new int[] {n, n});
  }
}
