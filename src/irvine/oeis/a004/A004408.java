package irvine.oeis.a004;

import irvine.oeis.gf.ThetaPowerSequence;

/**
 * A004408 Expansion of ( Sum_{n = -infinity..infinity} x^(n^2) )^(-7).
 * @author Sean A. Irvine
 */
public class A004408 extends ThetaPowerSequence {

  /** Construct the sequence. */
  public A004408() {
    super(-7, SeriesType.POWER, 1);
  }
}
