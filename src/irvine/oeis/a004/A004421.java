package irvine.oeis.a004;

import irvine.oeis.gf.ThetaPowerSequence;

/**
 * A004421 Expansion of (Sum_{n=-inf..inf} x^(n^2))^(-20).
 * @author Sean A. Irvine
 */
public class A004421 extends ThetaPowerSequence {

  /** Construct the sequence. */
  public A004421() {
    super(-20, SeriesType.POWER, 1);
  }
}
