package irvine.oeis.a004;

import irvine.oeis.gf.ThetaPowerSequence;

/**
 * A004424 Expansion of (Sum_{n=-inf..inf} x^(n^2))^(-23).
 * @author Sean A. Irvine
 */
public class A004424 extends ThetaPowerSequence {

  /** Construct the sequence. */
  public A004424() {
    super(-23, SeriesType.POWER, 1);
  }
}
