package irvine.oeis.a004;

import irvine.oeis.gf.ThetaPowerSequence;

/**
 * A004415 Expansion of (Sum_{n=-inf..inf} x^(n^2))^(-14).
 * @author Sean A. Irvine
 */
public class A004415 extends ThetaPowerSequence {

  /** Construct the sequence. */
  public A004415() {
    super(-14, SeriesType.POWER, 1);
  }
}
