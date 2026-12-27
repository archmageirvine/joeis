package irvine.oeis.a330;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;

/**
 * A330577 Inverse permutation to A330531.
 * @author Gregory Morse
 */
public class A330577 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A330577() {
    super(1, new A330531(), Z.ONE);
  }
}
