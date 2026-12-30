package irvine.oeis.a127;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;

/**
 * A127288 Signature-permutation of a Catalan automorphism: composition of A057508 and A127286.
 * @author Gregory Morse
 */
public class A127288 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A127288() {
    super(0, new A127287(), Z.ZERO);
  }
}
