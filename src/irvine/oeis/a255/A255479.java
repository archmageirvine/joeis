package irvine.oeis.a255;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;

/**
 * A255479 Inverse permutation to A255582.
 * @author Gregory Morse
 */
public class A255479 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A255479() {
    super(1, new A255582(), Z.ONE);
  }
}
