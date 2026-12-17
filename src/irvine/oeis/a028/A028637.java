package irvine.oeis.a028;

import irvine.oeis.gf.BinaryThetaPowerSequence;

/**
 * A028637 Expansion of (theta_3(z)*theta_3(18z)+theta_2(z)*theta_2(18z)).
 * @author Sean A. Irvine
 */
public class A028637 extends BinaryThetaPowerSequence {

  /** Construct the sequence. */
  public A028637() {
    super(18);
  }

  @Override
  protected int power() {
    return 1;
  }
}
