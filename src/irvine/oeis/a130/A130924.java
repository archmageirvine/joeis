package irvine.oeis.a130;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;

/**
 * A130924 Signature permutation of a Catalan automorphism: Inverse KROF-transform of automorphism *A120706.
 * @author Gregory Morse
 */
public class A130924 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A130924() {
    super(0, new A130923(), Z.ZERO);
  }
}
