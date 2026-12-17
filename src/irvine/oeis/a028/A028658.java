package irvine.oeis.a028;

import irvine.oeis.gf.BinaryThetaPowerSequence;

/**
 * A028658 Expansion of (theta_3(z)*theta_3(23z) + theta_2(z)*theta_2(23z))^2.
 * @author Sean A. Irvine
 */
public class A028658 extends BinaryThetaPowerSequence {

  /** Construct the sequence. */
  public A028658() {
    super(23);
  }

  @Override
  protected int power() {
    return 2;
  }
}
