package irvine.oeis.a127;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;

/**
 * A127382 Signature-permutation of the inverse of Callan's 2006 bijection (A127381) on Dyck Paths.
 * @author Gregory Morse
 */
public class A127382 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A127382() {
    super(0, new A127381(), Z.ZERO);
  }
}
