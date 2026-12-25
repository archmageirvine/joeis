package irvine.oeis.a128;

import irvine.oeis.DoubleQFactorialStatistic;

/**
 * A128086 A diagonal of the triangle A128084 of coefficients of q in the q-analog of the even double factorials: a(n) = A128084(n,n).
 * @author Gregory Morse
 */
public class A128086 extends DoubleQFactorialStatistic {

  /** Construct the sequence. */
  public A128086() {
    super(false, Statistic.DIAGONAL);
  }
}
