package irvine.oeis.a126;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;

/**
 * A126316 Signature-permutation of a Catalan automorphism: composition of A125976 and A069771.
 * @author Gregory Morse
 */
public class A126316 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A126316() {
    super(0, new A126315(), Z.ZERO);
  }
}
