package irvine.oeis.a028;

import irvine.oeis.gf.BinaryThetaPowerSequence;

/**
 * A028621 Expansion of (theta_3(z)*theta_3(14z)+theta_2(z)*theta_2(14z)).
 * @author Sean A. Irvine
 */
public class A028621 extends BinaryThetaPowerSequence {

  /** Construct the sequence. */
  public A028621() {
    super(14);
  }

  @Override
  protected int power() {
    return 1;
  }
}
