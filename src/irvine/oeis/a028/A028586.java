package irvine.oeis.a028;

import irvine.oeis.gf.BinaryThetaPowerSequence;

/**
 * A028586 Theta series of lattice with Gram matrix [2 1; 1 3].
 * @author Sean A. Irvine
 */
public class A028586 extends BinaryThetaPowerSequence {

  /** Construct the sequence. */
  public A028586() {
    super(5);
  }

  @Override
  protected int power() {
    return 1;
  }
}
