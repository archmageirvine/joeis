package irvine.oeis.a127;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;

/**
 * A127367 Inverse permutation to A127366.
 * @author Gregory Morse
 */
public class A127367 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A127367() {
    super(0, new A127366(), Z.ZERO);
  }
}
