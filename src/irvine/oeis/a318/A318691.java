package irvine.oeis.a318;

import irvine.math.z.Z;
import irvine.oeis.transform.SelfWeighSequence;

/**
 * A318691 Number of series-reduced powerful uniform rooted trees with n nodes.
 * @author Gregory Morse
 */
public class A318691 extends SelfWeighSequence {

  @Override
  protected Z term(final Z sets) {
    return mN == 1 ? Z.ONE : properDivisorSum(mN - 1);
  }
}
