package irvine.oeis.a126;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;

/**
 * A126314 Signature-permutation of a Catalan automorphism: composition of A125976 and A069772.
 * @author Gregory Morse
 */
public class A126314 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A126314() {
    super(0, new A126313(), Z.ZERO);
  }
}
