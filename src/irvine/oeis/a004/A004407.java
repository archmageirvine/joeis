package irvine.oeis.a004;

import irvine.oeis.gf.ThetaPowerSequence;

/**
 * A004407 Expansion of ( Sum_{n = -infinity..infinity} x^(n^2) )^(-6).
 * @author Sean A. Irvine
 */
public class A004407 extends ThetaPowerSequence {

  /** Construct the sequence. */
  public A004407() {
    super(-6, SeriesType.POWER, 1);
  }
}
