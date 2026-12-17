package irvine.oeis.a004;

import irvine.oeis.gf.ThetaPowerSequence;

/**
 * A004406 Expansion of 1 / (Sum_{n=-oo..oo} x^(n^2))^5.
 * @author Sean A. Irvine
 */
public class A004406 extends ThetaPowerSequence {

  /** Construct the sequence. */
  public A004406() {
    super(-5, SeriesType.POWER, 1);
  }
}
