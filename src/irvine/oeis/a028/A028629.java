package irvine.oeis.a028;

import irvine.oeis.gf.BinaryThetaPowerSequence;

/**
 * A028629 Expansion of (theta_3(z)*theta_3(16z)+theta_2(z)*theta_2(16z)).
 * @author Sean A. Irvine
 */
public class A028629 extends BinaryThetaPowerSequence {

  /** Construct the sequence. */
  public A028629() {
    super(16);
  }

  @Override
  protected int power() {
    return 1;
  }
}
