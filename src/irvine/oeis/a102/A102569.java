package irvine.oeis.a102;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;

/**
 * A102569 Inverse permutation to A102568.
 * @author Gregory Morse
 */
public class A102569 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A102569() {
    super(1, new A102568(), Z.ONE);
  }
}
