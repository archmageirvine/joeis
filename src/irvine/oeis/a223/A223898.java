package irvine.oeis.a223;

import irvine.math.series.RationalSeriesEnum;

/**
 * A223898 E.g.f.: A(x) = Sum_{n&gt;=0} (-log(1 - sin(n*x)))^n/n!.
 * @author Gregory Morse
 */
public class A223898 extends A223895 {

  /** Construct the sequence. */
  public A223898() {
    super(RationalSeriesEnum.SIN, true);
  }
}
