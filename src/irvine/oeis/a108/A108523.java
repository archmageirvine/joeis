package irvine.oeis.a108;

import irvine.math.z.Z;
import irvine.oeis.transform.SelfWeighSequence;

/**
 * A108523 Number of rooted identity trees with n generators.
 * @author Gregory Morse
 */
public class A108523 extends SelfWeighSequence {

  @Override
  protected Z term(final Z sets) {
    return sets.add(mN == 1 ? Z.ONE : mTerms.get(mN - 1));
  }
}
