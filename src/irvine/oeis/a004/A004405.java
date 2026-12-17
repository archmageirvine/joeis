package irvine.oeis.a004;

import irvine.oeis.gf.ThetaPowerSequence;

/**
 * A004405 Expansion of 1 / (Sum_{n=-oo..oo} x^(n^2))^4.
 * @author Sean A. Irvine
 */
public class A004405 extends ThetaPowerSequence {

  /** Construct the sequence. */
  public A004405() {
    super(-4, SeriesType.POWER, 1);
  }
}
