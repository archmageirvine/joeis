package irvine.oeis.a028;

import irvine.oeis.gf.BinaryThetaPowerSequence;

/**
 * A028577 Expansion of (theta_3(z)*theta_3(2z)+theta_2(z)*theta_2(2z))^2.
 * @author Sean A. Irvine
 */
public class A028577 extends BinaryThetaPowerSequence {

  /** Construct the sequence. */
  public A028577() {
    super(2);
  }

  @Override
  protected int power() {
    return 2;
  }
}
