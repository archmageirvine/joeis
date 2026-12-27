package irvine.oeis.a330;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;

/**
 * A330576 Inverse permutation to A330530.
 * @author Gregory Morse
 */
public class A330576 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A330576() {
    super(1, new A330530(), Z.ONE);
  }
}
