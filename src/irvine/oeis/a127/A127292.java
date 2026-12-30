package irvine.oeis.a127;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;

/**
 * A127292 Signature-permutation of the inverse of Elizalde's and Deutsch's 2003 bijection for Dyck paths.
 * @author Gregory Morse
 */
public class A127292 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A127292() {
    super(0, new A127291(), Z.ZERO);
  }
}
