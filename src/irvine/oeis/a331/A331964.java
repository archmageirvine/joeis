package irvine.oeis.a331;

import irvine.math.z.Z;
import irvine.oeis.transform.SelfWeighSequence;

/**
 * A331964 Number of semi-lone-child-avoiding rooted identity trees with n vertices.
 * @author Gregory Morse
 */
public class A331964 extends SelfWeighSequence {

  @Override
  protected Z term(final Z sets) {
    return mN <= 2 ? Z.ONE : mBs.get(mN - 1).subtract(mTerms.get(mN - 1));
  }
}
