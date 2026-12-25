package irvine.oeis.a128;

import irvine.oeis.DoubleQFactorialStatistic;

/**
 * A128085 Central coefficients of q in the q-analog of the even double factorials: a(n) = [q^([n^2/2])] Product_{j=1..n} (1-q^(2j))/(1-q).
 * @author Gregory Morse
 */
public class A128085 extends DoubleQFactorialStatistic {

  /** Construct the sequence. */
  public A128085() {
    super(false, Statistic.CENTRAL);
  }
}
