package irvine.oeis.a004;

import irvine.oeis.gf.ThetaPowerSequence;

/**
 * A004417 Expansion of (Sum x^(n^2), n = -inf .. inf )^(-16).
 * @author Sean A. Irvine
 */
public class A004417 extends ThetaPowerSequence {

  /** Construct the sequence. */
  public A004417() {
    super(-16, SeriesType.POWER, 1);
  }
}
