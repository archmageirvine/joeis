package irvine.oeis.a004;

import irvine.oeis.gf.ThetaPowerSequence;

/**
 * A004403 Expansion of 1/theta_3(q)^2 in powers of q.
 * @author Sean A. Irvine
 */
public class A004403 extends ThetaPowerSequence {

  /** Construct the sequence. */
  public A004403() {
    super(-2, SeriesType.POWER, 1);
  }
}
