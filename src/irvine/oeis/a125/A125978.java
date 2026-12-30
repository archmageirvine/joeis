package irvine.oeis.a125;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;

/**
 * A125978 Signature-permutation of a Catalan automorphism: composition of A125976 and A057163.
 * @author Gregory Morse
 */
public class A125978 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A125978() {
    super(0, new A125977(), Z.ZERO);
  }
}
