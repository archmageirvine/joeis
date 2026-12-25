package irvine.oeis.a128;

import irvine.oeis.DoubleQFactorialStatistic;

/**
 * A128082 A diagonal of the triangle A128080 of coefficients of q in the q-analog of the odd double factorials: a(n) = A128080(n+1,n).
 * @author Gregory Morse
 */
public class A128082 extends DoubleQFactorialStatistic {

  /** Construct the sequence. */
  public A128082() {
    super(true, Statistic.DIAGONAL);
  }
}
