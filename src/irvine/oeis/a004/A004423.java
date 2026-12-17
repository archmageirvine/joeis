package irvine.oeis.a004;

import irvine.oeis.gf.ThetaPowerSequence;

/**
 * A004423 Expansion of (Sum_{n=-inf..inf} x^(n^2))^(-22).
 * @author Sean A. Irvine
 */
public class A004423 extends ThetaPowerSequence {

  /** Construct the sequence. */
  public A004423() {
    super(-22, SeriesType.POWER, 1);
  }
}
