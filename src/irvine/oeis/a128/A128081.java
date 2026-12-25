package irvine.oeis.a128;

import irvine.oeis.DoubleQFactorialStatistic;

/**
 * A128081 Central coefficients of q in the q-analog of the odd double factorials: a(n) = [q^(n(n-1)/2)] Product_{j=1..n} (1-q^(2j-1))/(1-q).
 * @author Gregory Morse
 */
public class A128081 extends DoubleQFactorialStatistic {

  /** Construct the sequence. */
  public A128081() {
    super(true, Statistic.CENTRAL);
  }
}
