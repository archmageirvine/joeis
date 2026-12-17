package irvine.oeis.a200;

import irvine.oeis.array.RunningAverageRectangles;

/**
 * A200974 T(n,k) is the number of n X k 0..6 arrays with every row and column running average nondecreasing rightwards and downwards.
 * @author Gregory Morse
 */
public class A200974 extends RunningAverageRectangles {

  /** Construct the sequence. */
  public A200974() {
    super(7);
  }
}
