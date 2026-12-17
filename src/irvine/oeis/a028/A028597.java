package irvine.oeis.a028;

import irvine.oeis.gf.BinaryThetaPowerSequence;

/**
 * A028597 Expansion of theta_3(z) * theta_3(8*z) + theta_2(z) * theta_2(8*z) in powers of q^(1/4).
 * @author Sean A. Irvine
 */
public class A028597 extends BinaryThetaPowerSequence {

  /** Construct the sequence. */
  public A028597() {
    super(8);
  }

  @Override
  protected int power() {
    return 1;
  }
}
