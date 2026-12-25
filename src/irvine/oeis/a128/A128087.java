package irvine.oeis.a128;

import irvine.oeis.DoubleQFactorialStatistic;

/**
 * A128087 Sum of squared coefficients of q in the q-analog of the even double factorials.
 * @author Gregory Morse
 */
public class A128087 extends DoubleQFactorialStatistic {

  /** Construct the sequence. */
  public A128087() {
    super(false, Statistic.SQUARE_SUM);
  }
}
