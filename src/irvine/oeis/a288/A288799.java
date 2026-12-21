package irvine.oeis.a288;

import irvine.math.z.Z;
import irvine.oeis.GreedyProductOmega;
import irvine.oeis.PermutationInverseSequence;

/**
 * A288799 Inverse permutation to A288164.
 * @author Gregory Morse
 */
public class A288799 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A288799() {
    super(1, new GreedyProductOmega(2, 5), Z.ONE);
  }
}
