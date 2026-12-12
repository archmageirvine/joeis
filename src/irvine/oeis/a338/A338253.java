package irvine.oeis.a338;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;

/**
 * A338253 Inverse permutation to A338251.
 * @author Gregory Morse
 */
public class A338253 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A338253() {
    super(0, new A338251(), Z.ZERO);
  }
}
