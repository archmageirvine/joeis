package irvine.oeis.a232;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;

/**
 * A232560 Inverse permutation of the sequence of positive integers at A232559.
 * @author Gregory Morse
 */
public class A232560 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A232560() {
    super(1, new A232559(), Z.ONE);
  }
}
