package irvine.oeis.a130;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;

/**
 * A130920 Signature permutation of a Catalan automorphism: DEEPEN-transform of automorphism *A057512.
 * @author Gregory Morse
 */
public class A130920 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A130920() {
    super(0, new A130919(), Z.ZERO);
  }
}
