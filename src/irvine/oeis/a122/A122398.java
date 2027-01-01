package irvine.oeis.a122;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;

/**
 * A122398 Sequence is inverse permutation to A122397.
 * @author Gregory Morse
 */
public class A122398 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A122398() {
    super(1, new A122397(), Z.ONE);
  }
}
