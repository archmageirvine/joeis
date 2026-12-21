package irvine.oeis.a317;

import irvine.math.z.Z;
import irvine.oeis.transform.SelfWeighSequence;

/**
 * A317712 Number of uniform rooted trees with n nodes.
 * @author Gregory Morse
 */
public class A317712 extends SelfWeighSequence {

  @Override
  protected Z term(final Z sets) {
    return mN == 1 ? Z.ONE : properDivisorSum(mN - 1).add(mBs.get(mN - 1));
  }
}
