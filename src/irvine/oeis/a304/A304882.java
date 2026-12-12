package irvine.oeis.a304;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;

/**
 * A304882 Inverse permutation to A304881.
 * @author Gregory Morse
 */
public class A304882 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A304882() {
    super(1, new A304881(), Z.ONE);
  }
}
