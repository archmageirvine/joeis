package irvine.oeis.a028;

import irvine.oeis.gf.BinaryThetaPowerSequence;

/**
 * A028609 Expansion of (theta_3(z)*theta_3(11z) + theta_2(z)*theta_2(11z)).
 * @author Sean A. Irvine
 */
public class A028609 extends BinaryThetaPowerSequence {

  /** Construct the sequence. */
  public A028609() {
    super(11);
  }

  @Override
  protected int power() {
    return 1;
  }
}
