package irvine.oeis.a225;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;
import irvine.oeis.a121.A121216;

/**
 * A225047 Inverse permutation to A121216.
 * @author Gregory Morse
 */
public class A225047 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A225047() {
    super(1, new A121216(), Z.ONE);
  }
}
