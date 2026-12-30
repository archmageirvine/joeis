package irvine.oeis.a154;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;

/**
 * A154446 Permutation of nonnegative integers: The inverse of A154445.
 * @author Gregory Morse
 */
public class A154446 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A154446() {
    super(0, new A154445(), Z.ZERO);
  }
}
