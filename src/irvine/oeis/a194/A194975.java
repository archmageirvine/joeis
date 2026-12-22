package irvine.oeis.a194;

import irvine.math.z.Z;
import irvine.oeis.InsertionFractalSequence;
import irvine.oeis.LambdaSequence;

/**
 * A194975 Inverse permutation of A194974; every positive integer occurs exactly once.
 * @author Gregory Morse
 */
public class A194975 extends InsertionFractalSequence {

  /** Construct the sequence. */
  public A194975() {
    super(new LambdaSequence(1, n -> Z.valueOf(1 + (n - 1) / 4 + (n - 1) % 4)), Mode.INVERSE);
  }
}
