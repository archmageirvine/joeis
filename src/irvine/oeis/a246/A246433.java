package irvine.oeis.a246;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;
import irvine.oeis.a113.A113963;

/**
 * A246433 Inverse permutation to A113963.
 * @author Gregory Morse
 */
public class A246433 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A246433() {
    super(1, new A113963(), Z.ONE);
  }
}
