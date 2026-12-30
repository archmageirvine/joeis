package irvine.oeis.a266;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;

/**
 * A266154 Inverse permutation to A266089.
 * @author Gregory Morse
 */
public class A266154 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A266154() {
    super(0, new A266089(), Z.ZERO);
  }
}
