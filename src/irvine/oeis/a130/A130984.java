package irvine.oeis.a130;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;

/**
 * A130984 Signature permutation of a Catalan automorphism: row 6 of A122287 and A122288.
 * @author Gregory Morse
 */
public class A130984 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A130984() {
    super(0, new A130983(), Z.ZERO);
  }
}
