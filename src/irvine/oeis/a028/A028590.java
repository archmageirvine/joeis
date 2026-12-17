package irvine.oeis.a028;

import irvine.oeis.gf.BinaryThetaPowerSequence;

/**
 * A028590 Expansion of (theta_3(z)*theta_3(6z)+theta_2(z)*theta_2(6z)).
 * @author Sean A. Irvine
 */
public class A028590 extends BinaryThetaPowerSequence {

  /** Construct the sequence. */
  public A028590() {
    super(6);
  }

  @Override
  protected int power() {
    return 1;
  }
}
