package irvine.oeis.a358;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;

/**
 * A358141 Inverse permutation to A358122.
 * @author Gregory Morse
 */
public class A358141 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A358141() {
    super(1, new A358122(), Z.ONE);
  }
}
