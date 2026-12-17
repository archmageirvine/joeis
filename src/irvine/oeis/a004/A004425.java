package irvine.oeis.a004;

import irvine.oeis.gf.ThetaPowerSequence;

/**
 * A004425 Expansion of (Sum x^(n^2), n = -inf .. inf )^(-24).
 * @author Sean A. Irvine
 */
public class A004425 extends ThetaPowerSequence {

  /** Construct the sequence. */
  public A004425() {
    super(-24, SeriesType.POWER, 1);
  }
}
