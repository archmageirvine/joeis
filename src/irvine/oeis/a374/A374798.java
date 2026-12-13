package irvine.oeis.a374;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;

/**
 * A374798 Inverse permutation to A374797.
 * @author Gregory Morse
 */
public class A374798 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A374798() {
    super(1, new A374797(), Z.ONE);
  }
}
