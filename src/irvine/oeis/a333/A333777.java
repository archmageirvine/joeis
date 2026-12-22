package irvine.oeis.a333;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;

/**
 * A333777 Inverse permutation to A333776.
 * @author Gregory Morse
 */
public class A333777 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A333777() {
    super(0, new A333776(), Z.ZERO);
  }
}
