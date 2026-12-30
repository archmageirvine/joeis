package irvine.oeis.a125;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;

/**
 * A125984 Signature-permutation of a Catalan automorphism: A057163-conjugate of A125982.
 * @author Gregory Morse
 */
public class A125984 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A125984() {
    super(0, new A125983(), Z.ZERO);
  }
}
