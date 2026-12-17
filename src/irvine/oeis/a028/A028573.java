package irvine.oeis.a028;

import irvine.oeis.gf.BinaryThetaPowerSequence;

/**
 * A028573 Expansion of theta_3(z)*theta_3(4z)+theta_2(z)*theta_2(4z).
 * @author Sean A. Irvine
 */
public class A028573 extends BinaryThetaPowerSequence {

  /** Construct the sequence. */
  public A028573() {
    super(4);
  }

  @Override
  protected int power() {
    return 1;
  }
}
