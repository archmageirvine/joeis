package irvine.oeis.a004;

import irvine.oeis.gf.ThetaPowerSequence;

/**
 * A004414 Expansion of (Sum_{n=-inf..inf} x^(n^2))^(-13).
 * @author Sean A. Irvine
 */
public class A004414 extends ThetaPowerSequence {

  /** Construct the sequence. */
  public A004414() {
    super(-13, SeriesType.POWER, 1);
  }
}
