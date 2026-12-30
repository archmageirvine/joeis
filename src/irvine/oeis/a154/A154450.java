package irvine.oeis.a154;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;

/**
 * A154450 Signature permutation of a Catalan bijection: The inverse of A154449.
 * @author Gregory Morse
 */
public class A154450 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A154450() {
    super(0, new A154449(), Z.ZERO);
  }
}
