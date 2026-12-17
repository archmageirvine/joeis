package irvine.oeis.a004;

import irvine.oeis.gf.ThetaPowerSequence;

/**
 * A004419 Expansion of (Sum_{n=-inf..inf} x^(n^2))^(-18).
 * @author Sean A. Irvine
 */
public class A004419 extends ThetaPowerSequence {

  /** Construct the sequence. */
  public A004419() {
    super(-18, SeriesType.POWER, 1);
  }
}
