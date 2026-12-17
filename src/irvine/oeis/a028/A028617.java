package irvine.oeis.a028;

import irvine.oeis.gf.BinaryThetaPowerSequence;

/**
 * A028617 Expansion of (theta_3(z)*theta_3(13z) + theta_2(z)*theta_2(13z)).
 * @author Sean A. Irvine
 */
public class A028617 extends BinaryThetaPowerSequence {

  /** Construct the sequence. */
  public A028617() {
    super(13);
  }

  @Override
  protected int power() {
    return 1;
  }
}
