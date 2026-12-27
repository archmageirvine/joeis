package irvine.oeis.a398;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;

/**
 * A398281 Inverse permutation to A398280.
 * @author Gregory Morse
 */
public class A398281 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A398281() {
    super(0, new A398280(), Z.ZERO);
  }
}
