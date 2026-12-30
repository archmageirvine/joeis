package irvine.oeis.a154;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;

/**
 * A154454 Signature permutation of a Catalan bijection: The inverse of A154453.
 * @author Gregory Morse
 */
public class A154454 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A154454() {
    super(0, new A154453(), Z.ZERO);
  }
}
