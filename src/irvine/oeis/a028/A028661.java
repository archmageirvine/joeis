package irvine.oeis.a028;

import irvine.oeis.gf.BinaryThetaPowerSequence;

/**
 * A028661 Expansion of (theta_3(z)*theta_3(24z)+theta_2(z)*theta_2(24z)) in powers of q^(1/4).
 * @author Sean A. Irvine
 */
public class A028661 extends BinaryThetaPowerSequence {

  /** Construct the sequence. */
  public A028661() {
    super(24);
  }

  @Override
  protected int power() {
    return 1;
  }
}
