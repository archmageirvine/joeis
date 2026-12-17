package irvine.oeis.a004;

import irvine.oeis.gf.ThetaPowerSequence;

/**
 * A004409 Expansion of ( Sum_{n = -infinity..infinity} x^(n^2) )^(-8).
 * @author Sean A. Irvine
 */
public class A004409 extends ThetaPowerSequence {

  /** Construct the sequence. */
  public A004409() {
    super(-8, SeriesType.POWER, 1);
  }
}
