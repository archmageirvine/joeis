package irvine.oeis.a028;

import irvine.oeis.gf.BinaryThetaPowerSequence;

/**
 * A028594 Expansion of (theta_3(q) * theta_3(q^7) + theta_2(q) * theta_2(q^7))^2 in powers of q.
 * @author Sean A. Irvine
 */
public class A028594 extends BinaryThetaPowerSequence {

  /** Construct the sequence. */
  public A028594() {
    super(7);
  }

  @Override
  protected int power() {
    return 2;
  }
}
