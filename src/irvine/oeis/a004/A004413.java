package irvine.oeis.a004;

import irvine.oeis.gf.ThetaPowerSequence;

/**
 * A004413 Expansion of ( Sum_{n = -infinity..infinity} x^(n^2) )^(-12).
 * @author Sean A. Irvine
 */
public class A004413 extends ThetaPowerSequence {

  /** Construct the sequence. */
  public A004413() {
    super(-12, SeriesType.POWER, 1);
  }
}
