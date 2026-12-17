package irvine.oeis.a028;

import irvine.oeis.gf.BinaryThetaPowerSequence;

/**
 * A028613 Expansion of theta_3(q) * theta_3(q^12) + theta_2(q) * theta_2(q^12) in powers of q^(1/4).
 * @author Sean A. Irvine
 */
public class A028613 extends BinaryThetaPowerSequence {

  /** Construct the sequence. */
  public A028613() {
    super(12);
  }

  @Override
  protected int power() {
    return 1;
  }
}
