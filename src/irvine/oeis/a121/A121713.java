package irvine.oeis.a121;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;

/**
 * A121713 Inverse permutation to A121711.
 * @author Gregory Morse
 */
public class A121713 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A121713() {
    super(1, new A121711(), Z.ONE);
  }
}
