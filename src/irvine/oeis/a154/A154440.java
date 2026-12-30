package irvine.oeis.a154;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;

/**
 * A154440 Permutation of nonnegative integers: the inverse of A154439.
 * @author Gregory Morse
 */
public class A154440 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A154440() {
    super(0, new A154439(), Z.ZERO);
  }
}
