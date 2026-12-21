package irvine.oeis.a317;

import irvine.math.z.Z;
import irvine.oeis.transform.SelfWeighSequence;

/**
 * A317880 Number of series-reduced free pure symmetric identity multifunctions (with empty expressions allowed) with one atom and n positions.
 * @author Gregory Morse
 */
public class A317880 extends SelfWeighSequence {

  @Override
  protected Z term(final Z sets) {
    return mN == 1 ? Z.ONE : convolution(false).add(mTerms.get(mN - 1));
  }
}
