package irvine.oeis.a127;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;

/**
 * A127380 Signature-permutation of the inverse of Callan's 2006 bijection on Dyck Paths, mirrored version (A057164-conjugate).
 * @author Gregory Morse
 */
public class A127380 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A127380() {
    super(0, new A127379(), Z.ZERO);
  }
}
