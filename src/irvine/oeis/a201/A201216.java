package irvine.oeis.a201;

import irvine.oeis.RunningAverageGrid;

/**
 * A201216 T(n,k)=Number of nXk 0..3 arrays with every row and column running average nondecreasing rightwards and downwards.
 * @author Gregory Morse
 */
public class A201216 extends RunningAverageGrid {

  /** Construct the sequence. */
  public A201216() {
    super(1, 1, 1, 4, Condition.NONE);
  }
}
