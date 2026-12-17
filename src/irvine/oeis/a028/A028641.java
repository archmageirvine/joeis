package irvine.oeis.a028;

import irvine.oeis.gf.BinaryThetaPowerSequence;

/**
 * A028641 Expansion of theta_3(q) * theta_3(q^19) + theta_2(q) * theta_2(q^19) in powers of q.
 * @author Sean A. Irvine
 */
public class A028641 extends BinaryThetaPowerSequence {

  /** Construct the sequence. */
  public A028641() {
    super(19);
  }

  @Override
  protected int power() {
    return 1;
  }
}
