package irvine.oeis.a288;

import irvine.math.z.Z;
import irvine.oeis.GreedyProductOmega;
import irvine.oeis.PermutationInverseSequence;

/**
 * A288800 Inverse permutation to A288171.
 * @author Gregory Morse
 */
public class A288800 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A288800() {
    super(1, new GreedyProductOmega(3, 5), Z.ONE);
  }
}
