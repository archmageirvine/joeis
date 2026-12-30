package irvine.oeis.a154;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;

/**
 * A154456 Signature permutation of a Catalan bijection: The inverse of A154455.
 * @author Gregory Morse
 */
public class A154456 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A154456() {
    super(0, new A154455(), Z.ZERO);
  }
}
