package irvine.oeis.a004;

import irvine.oeis.gf.ThetaPowerSequence;

/**
 * A004418 Expansion of (Sum_{n=-inf..inf} x^(n^2))^(-17).
 * @author Sean A. Irvine
 */
public class A004418 extends ThetaPowerSequence {

  /** Construct the sequence. */
  public A004418() {
    super(-17, SeriesType.POWER, 1);
  }
}
