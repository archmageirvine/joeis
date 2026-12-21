package irvine.oeis.a285;

import irvine.math.z.Z;
import irvine.oeis.GreedyProductOmega;
import irvine.oeis.PermutationInverseSequence;

/**
 * A285488 Inverse permutation to A285487.
 * @author Gregory Morse
 */
public class A285488 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A285488() {
    super(1, new GreedyProductOmega(1, 5), Z.ONE);
  }
}
