package irvine.oeis.a194;

import irvine.math.z.Z;
import irvine.oeis.InsertionFractalSequence;
import irvine.oeis.LambdaSequence;

/**
 * A194967 Inverse permutation of A194966; every positive integer occurs exactly once.
 * @author Gregory Morse
 */
public class A194967 extends InsertionFractalSequence {

  /** Construct the sequence. */
  public A194967() {
    super(new LambdaSequence(1, n -> Z.valueOf(1 + (n - 1) / 5 + (n - 1) % 5)), Mode.INVERSE);
  }
}
