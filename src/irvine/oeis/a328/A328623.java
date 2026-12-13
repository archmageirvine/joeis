package irvine.oeis.a328;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;

/**
 * A328623 Inverse permutation to A328622.
 * @author Gregory Morse
 */
public class A328623 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A328623() {
    super(0, new A328622(), Z.ZERO);
  }
}
