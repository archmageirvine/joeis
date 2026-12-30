package irvine.oeis.a130;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;

/**
 * A130926 Signature permutation of a Catalan automorphism: Inverse KROF-transform of automorphism *A120705.
 * @author Gregory Morse
 */
public class A130926 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A130926() {
    super(0, new A130925(), Z.ZERO);
  }
}
