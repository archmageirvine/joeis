package irvine.oeis.a318;

import irvine.math.z.Z;
import irvine.oeis.transform.SelfWeighSequence;

/**
 * A318689 Number of powerful uniform rooted trees with n nodes.
 * @author Gregory Morse
 */
public class A318689 extends SelfWeighSequence {

  @Override
  protected Z term(final Z sets) {
    return mN == 1 ? Z.ONE : properDivisorSum(mN - 1).add(mTerms.get(mN - 1));
  }
}
