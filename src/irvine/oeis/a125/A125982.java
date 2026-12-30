package irvine.oeis.a125;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;

/**
 * A125982 Signature-permutation of the inverse of Deutsch's 2000 bijection on ordered trees.
 * @author Gregory Morse
 */
public class A125982 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A125982() {
    super(0, new A125981(), Z.ZERO);
  }
}
