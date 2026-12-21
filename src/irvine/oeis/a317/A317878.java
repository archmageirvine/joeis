package irvine.oeis.a317;

import irvine.math.z.Z;
import irvine.oeis.transform.SelfWeighSequence;

/**
 * A317878 Number of free pure symmetric identity multifunctions with one atom and n positions.
 * @author Gregory Morse
 */
public class A317878 extends SelfWeighSequence {

  @Override
  protected Z term(final Z sets) {
    return mN == 1 ? Z.ONE : convolution(true);
  }
}
