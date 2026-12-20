package irvine.oeis.a029;

import irvine.math.z.Z;
import irvine.oeis.transform.EulerTransform;

/**
 * A029840 Expansion of Product_{m&gt;=1} ((1+q^(2*m-1))/(1+q^(2*m)))^3.
 * @author Sean A. Irvine
 */
public class A029840 extends EulerTransform {

  /** Construct the sequence. */
  public A029840() {
    super(0, 1);
  }

  protected int power() {
    return 3;
  }

  @Override
  protected Z advance() {
    // Replace 1 + x^k by (1 - x^(2k))/(1 - x^k).
    return (mN & 1) == 1 ? Z.valueOf(power()) : (mN & 3) == 2 ? Z.valueOf(-2L * power()) : Z.ZERO;
  }
}
