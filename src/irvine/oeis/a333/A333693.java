package irvine.oeis.a333;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;

/**
 * A333693 Inverse permutation to A333692.
 * @author Gregory Morse
 */
public class A333693 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A333693() {
    super(0, new A333692(), Z.ZERO);
  }
}
