package irvine.oeis.a028;

import irvine.oeis.gf.BinaryThetaPowerSequence;

/**
 * A028625 Expansion of (theta_3(z)*theta_3(15z)+theta_2(z)*theta_2(15z)).
 * @author Sean A. Irvine
 */
public class A028625 extends BinaryThetaPowerSequence {

  /** Construct the sequence. */
  public A028625() {
    super(15);
  }

  @Override
  protected int power() {
    return 1;
  }
}
