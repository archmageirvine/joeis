package irvine.oeis.a028;

import irvine.oeis.gf.BinaryThetaPowerSequence;

/**
 * A028605 Expansion of (theta_3(z)*theta_3(10z)+theta_2(z)*theta_2(10z)).
 * @author Sean A. Irvine
 */
public class A028605 extends BinaryThetaPowerSequence {

  /** Construct the sequence. */
  public A028605() {
    super(10);
  }

  @Override
  protected int power() {
    return 1;
  }
}
