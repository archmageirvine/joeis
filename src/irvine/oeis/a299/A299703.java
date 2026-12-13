package irvine.oeis.a299;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;

/**
 * A299703 Inverse permutation to A299441.
 * @author Gregory Morse
 */
public class A299703 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A299703() {
    super(1, new A299441(), Z.ONE);
  }
}
