package irvine.oeis.a028;

import irvine.oeis.gf.BinaryThetaPowerSequence;

/**
 * A028633 Expansion of (theta_3(z)*theta_3(17z) + theta_2(z)*theta_2(17z)).
 * @author Sean A. Irvine
 */
public class A028633 extends BinaryThetaPowerSequence {

  /** Construct the sequence. */
  public A028633() {
    super(17);
  }

  @Override
  protected int power() {
    return 1;
  }
}
