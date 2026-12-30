package irvine.oeis.a154;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;

/**
 * A154442 Permutation of nonnegative integers: the inverse of A154441.
 * @author Gregory Morse
 */
public class A154442 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A154442() {
    super(0, new A154441(), Z.ZERO);
  }
}
