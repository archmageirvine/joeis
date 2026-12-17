package irvine.oeis.a004;

import irvine.oeis.gf.ThetaPowerSequence;

/**
 * A004416 Expansion of (Sum_{n=-inf..inf} x^(n^2))^(-15).
 * @author Sean A. Irvine
 */
public class A004416 extends ThetaPowerSequence {

  /** Construct the sequence. */
  public A004416() {
    super(-15, SeriesType.POWER, 1);
  }
}
