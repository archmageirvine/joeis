package irvine.oeis.a028;

import irvine.oeis.gf.BinaryThetaPowerSequence;

/**
 * A028645 Expansion of (theta_3(z)*theta_3(20z)+theta_2(z)*theta_2(20z)).
 * @author Sean A. Irvine
 */
public class A028645 extends BinaryThetaPowerSequence {

  /** Construct the sequence. */
  public A028645() {
    super(20);
  }

  @Override
  protected int power() {
    return 1;
  }
}
