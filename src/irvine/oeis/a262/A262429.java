package irvine.oeis.a262;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;

/**
 * A262429 Inverse permutation to A262411.
 * @author Gregory Morse
 */
public class A262429 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A262429() {
    super(1, new A262411(), Z.ONE);
  }
}
