package irvine.oeis.a303;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;

/**
 * A303768 Inverse permutation to A303767.
 * @author Gregory Morse
 */
public class A303768 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A303768() {
    super(0, new A303767(), Z.ZERO);
  }
}
