package irvine.oeis.a004;

import irvine.oeis.gf.ThetaPowerSequence;

/**
 * A004411 Expansion of ( Sum_{n = -infinity..infinity} x^(n^2) )^(-10).
 * @author Sean A. Irvine
 */
public class A004411 extends ThetaPowerSequence {

  /** Construct the sequence. */
  public A004411() {
    super(-10, SeriesType.POWER, 1);
  }
}
