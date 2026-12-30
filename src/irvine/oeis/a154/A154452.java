package irvine.oeis.a154;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;

/**
 * A154452 Signature permutation of a Catalan bijection: The inverse of A154451.
 * @author Gregory Morse
 */
public class A154452 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A154452() {
    super(0, new A154451(), Z.ZERO);
  }
}
