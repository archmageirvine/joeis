package irvine.oeis.a004;

import irvine.oeis.gf.ThetaPowerSequence;

/**
 * A004410 Expansion of ( Sum_{n = -infinity..infinity} x^(n^2) )^(-9).
 * @author Sean A. Irvine
 */
public class A004410 extends ThetaPowerSequence {

  /** Construct the sequence. */
  public A004410() {
    super(-9, SeriesType.POWER, 1);
  }
}
