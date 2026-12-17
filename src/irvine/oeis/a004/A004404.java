package irvine.oeis.a004;

import irvine.oeis.gf.ThetaPowerSequence;

/**
 * A004404 Expansion of  1 / (Sum_{n=-oo..oo} x^(n^2))^3.
 * @author Sean A. Irvine
 */
public class A004404 extends ThetaPowerSequence {

  /** Construct the sequence. */
  public A004404() {
    super(-3, SeriesType.POWER, 1);
  }
}
