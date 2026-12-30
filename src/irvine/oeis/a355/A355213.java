package irvine.oeis.a355;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;

/**
 * A355213 Inverse permutation to A355212.
 * @author Gregory Morse
 */
public class A355213 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A355213() {
    super(1, new A355212(), Z.ONE);
  }
}
