package irvine.oeis.a331;

import irvine.math.z.Z;
import irvine.oeis.transform.SelfEulerSequence;

/**
 * A331934 Number of semi-lone-child-avoiding rooted trees with n unlabeled vertices.
 * @author Gregory Morse
 */
public class A331934 extends SelfEulerSequence {

  /** Construct the sequence. */
  public A331934() {
    super(1);
  }

  @Override
  protected Z advance() {
    return mN <= 2 ? Z.ONE : mBs.get(mN - 1).subtract(mAs.get(mN - 1));
  }
}
