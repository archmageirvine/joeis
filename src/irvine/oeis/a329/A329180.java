package irvine.oeis.a329;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;

/**
 * A329180 Inverse permutation to A329101.
 * @author Gregory Morse
 */
public class A329180 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A329180() {
    super(0, new A329101(), Z.ZERO);
  }
}
