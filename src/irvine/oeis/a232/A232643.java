package irvine.oeis.a232;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;

/**
 * A232643 Inverse permutation of the sequence of positive integers at A232642.
 * @author Gregory Morse
 */
public class A232643 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A232643() {
    super(1, new A232642(), Z.ONE);
  }
}
