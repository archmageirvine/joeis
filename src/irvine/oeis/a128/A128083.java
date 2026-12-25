package irvine.oeis.a128;

import irvine.oeis.DoubleQFactorialStatistic;

/**
 * A128083 Sum of squared coefficients of q in the q-analog of the odd double factorials.
 * @author Gregory Morse
 */
public class A128083 extends DoubleQFactorialStatistic {

  /** Construct the sequence. */
  public A128083() {
    super(true, Statistic.SQUARE_SUM);
  }
}
