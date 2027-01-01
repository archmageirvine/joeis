package irvine.oeis.a223;

import irvine.math.series.RationalSeriesEnum;

/**
 * A223897 E.g.f.: A(x) = Sum_{n&gt;=0} 1/n! * Product_{k=1..n} -log(1 - sin(k*x)).
 * @author Gregory Morse
 */
public class A223897 extends A223895 {

  /** Construct the sequence. */
  public A223897() {
    super(RationalSeriesEnum.SIN, false);
  }
}
