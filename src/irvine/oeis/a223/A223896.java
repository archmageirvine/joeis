package irvine.oeis.a223;

import irvine.math.series.RationalSeriesEnum;

/**
 * A223896 E.g.f.: A(x) = Sum_{n&gt;=0} (-log(1 - sinh(n*x)))^n/n!.
 * @author Gregory Morse
 */
public class A223896 extends A223895 {

  /** Construct the sequence. */
  public A223896() {
    super(RationalSeriesEnum.SINH, true);
  }
}
