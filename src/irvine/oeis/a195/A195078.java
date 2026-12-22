package irvine.oeis.a195;

import irvine.math.z.Z;
import irvine.oeis.InsertionFractalSequence;
import irvine.oeis.LambdaSequence;

/**
 * A195078 Inverse permutation of A195077; every positive integer occurs exactly once.
 * @author Gregory Morse
 */
public class A195078 extends InsertionFractalSequence {

  /** Construct the sequence. */
  public A195078() {
    super(new LambdaSequence(1, n -> Z.valueOf(1 + n / 3)), Mode.INVERSE);
  }
}
