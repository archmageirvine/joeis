package irvine.oeis.a028;

import irvine.oeis.gf.BinaryThetaPowerSequence;

/**
 * A028653 Expansion of (theta_3(z)*theta_3(22z)+theta_2(z)*theta_2(22z)).
 * @author Sean A. Irvine
 */
public class A028653 extends BinaryThetaPowerSequence {

  /** Construct the sequence. */
  public A028653() {
    super(22);
  }

  @Override
  protected int power() {
    return 1;
  }
}
