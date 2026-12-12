package irvine.oeis.a358;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;

/**
 * A358143 Inverse permutation to A358124.
 * @author Gregory Morse
 */
public class A358143 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A358143() {
    super(1, new A358124(), Z.ONE);
  }
}
