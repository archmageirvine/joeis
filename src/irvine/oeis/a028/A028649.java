package irvine.oeis.a028;

import irvine.oeis.gf.BinaryThetaPowerSequence;

/**
 * A028649 Expansion of (theta_3(z)*theta_3(21z) + theta_2(z)*theta_2(21z)).
 * @author Sean A. Irvine
 */
public class A028649 extends BinaryThetaPowerSequence {

  /** Construct the sequence. */
  public A028649() {
    super(21);
  }

  @Override
  protected int power() {
    return 1;
  }
}
