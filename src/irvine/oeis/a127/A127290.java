package irvine.oeis.a127;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;

/**
 * A127290 Signature-permutation of a Catalan automorphism: composition of A057164 and A127292.
 * @author Gregory Morse
 */
public class A127290 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A127290() {
    super(0, new A127289(), Z.ZERO);
  }
}
