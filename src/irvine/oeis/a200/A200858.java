package irvine.oeis.a200;

import irvine.oeis.array.RunningAverageRectangles;

/**
 * A200858 T(n,k) = Number of n X k 0..4 arrays with every row and column running average nondecreasing rightwards and downwards.
 * @author Gregory Morse
 */
public class A200858 extends RunningAverageRectangles {

  /** Construct the sequence. */
  public A200858() {
    super(5);
  }
}
