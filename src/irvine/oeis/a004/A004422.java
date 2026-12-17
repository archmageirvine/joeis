package irvine.oeis.a004;

import irvine.oeis.gf.ThetaPowerSequence;

/**
 * A004422 Expansion of (Sum_{n=-inf..inf} x^(n^2))^(-21).
 * @author Sean A. Irvine
 */
public class A004422 extends ThetaPowerSequence {

  /** Construct the sequence. */
  public A004422() {
    super(-21, SeriesType.POWER, 1);
  }
}
