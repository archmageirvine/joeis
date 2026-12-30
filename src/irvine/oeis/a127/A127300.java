package irvine.oeis.a127;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;

/**
 * A127300 Signature-permutation of A057164-conjugate of the inverse of Elizalde's and Deutsch's 2003 bijection for Dyck paths.
 * @author Gregory Morse
 */
public class A127300 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A127300() {
    super(0, new A127299(), Z.ZERO);
  }
}
