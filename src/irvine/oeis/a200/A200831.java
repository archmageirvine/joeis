package irvine.oeis.a200;

import irvine.oeis.array.RunningAverageRectangles;

/**
 * A200831 T(n,k)=Number of nXk 0..5 arrays with every row and column running average nondecreasing rightwards and downwards.
 * @author Gregory Morse
 */
public class A200831 extends RunningAverageRectangles {

  /** Construct the sequence. */
  public A200831() {
    super(6);
  }
}
