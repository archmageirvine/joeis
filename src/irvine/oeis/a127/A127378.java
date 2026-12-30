package irvine.oeis.a127;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;

/**
 * A127378 Signature-permutation of a Catalan automorphism, inverse of A127377.
 * @author Gregory Morse
 */
public class A127378 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A127378() {
    super(0, new A127377(), Z.ZERO);
  }
}
