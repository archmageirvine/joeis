package irvine.oeis.a285;

import irvine.math.z.Z;
import irvine.oeis.GreedyProductOmega;
import irvine.oeis.PermutationInverseSequence;

/**
 * A285656 Inverse permutation to A285655.
 * @author Gregory Morse
 */
public class A285656 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A285656() {
    super(1, new GreedyProductOmega(1, 6), Z.ONE);
  }
}
