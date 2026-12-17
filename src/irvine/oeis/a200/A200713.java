package irvine.oeis.a200;

import irvine.oeis.array.RunningAverageRectangles;

/**
 * A200713 T(n,k)=Number of nXk 0..7 arrays with every row and column running average nondecreasing rightwards and downwards.
 * @author Gregory Morse
 */
public class A200713 extends RunningAverageRectangles {

  /** Construct the sequence. */
  public A200713() {
    super(8);
  }
}
