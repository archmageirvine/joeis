package irvine.oeis.a201;

import irvine.oeis.RunningAverageGrid;
import irvine.oeis.RunningAverageGrid.Condition;

/**
 * A201503 T(n,k)=Number of nXk 0..1 arrays with every row and column running average nondecreasing rightwards and downwards, and the number of instances of each value within one of each other.
 * @author Gregory Morse
 */
public class A201503 extends RunningAverageGrid {

  /** Construct the sequence. */
  public A201503() {
    super(1, 1, 1, 2, Condition.BALANCED);
  }
}
