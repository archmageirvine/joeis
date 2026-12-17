package irvine.oeis.a004;

import irvine.oeis.gf.ThetaPowerSequence;

/**
 * A004412 Expansion of ( Sum_{n = -infinity..infinity} x^(n^2) )^(-11).
 * @author Sean A. Irvine
 */
public class A004412 extends ThetaPowerSequence {

  /** Construct the sequence. */
  public A004412() {
    super(-11, SeriesType.POWER, 1);
  }
}
