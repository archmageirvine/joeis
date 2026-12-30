package irvine.oeis.a130;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;

/**
 * A130922 Signature permutation of a Catalan automorphism: composition of automorphisms *A057164 and *A074683.
 * @author Gregory Morse
 */
public class A130922 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A130922() {
    super(0, new A130921(), Z.ZERO);
  }
}
