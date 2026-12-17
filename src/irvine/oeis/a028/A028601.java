package irvine.oeis.a028;

import irvine.oeis.gf.BinaryThetaPowerSequence;

/**
 * A028601 Expansion of (theta_3(z)*theta_3(9z) + theta_2(z)*theta_2(9z)).
 * @author Sean A. Irvine
 */
public class A028601 extends BinaryThetaPowerSequence {

  /** Construct the sequence. */
  public A028601() {
    super(9);
  }

  @Override
  protected int power() {
    return 1;
  }
}
