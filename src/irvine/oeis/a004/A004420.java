package irvine.oeis.a004;

import irvine.oeis.gf.ThetaPowerSequence;

/**
 * A004420 Expansion of (Sum_{n=-inf..inf} x^(n^2))^(-19).
 * @author Sean A. Irvine
 */
public class A004420 extends ThetaPowerSequence {

  /** Construct the sequence. */
  public A004420() {
    super(-19, SeriesType.POWER, 1);
  }
}
