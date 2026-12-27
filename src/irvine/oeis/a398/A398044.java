package irvine.oeis.a398;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;

/**
 * A398044 Inverse permutation to A398043.
 * @author Gregory Morse
 */
public class A398044 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A398044() {
    super(0, new A398043(), Z.ZERO);
  }
}
