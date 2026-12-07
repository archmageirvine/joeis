package irvine.oeis.a195;

import irvine.math.z.Z;
import irvine.oeis.InsertionFractalSequence;
import irvine.oeis.LambdaSequence;

/**
 * A195096 Inverse permutation of A195083; every positive integer occurs exactly once.
 * @author Gregory Morse
 */
public class A195096 extends InsertionFractalSequence {

  /** Construct the sequence. */
  public A195096() {
    super(new LambdaSequence(1, k -> Z.valueOf(1 + 2 * k / 3)), Mode.INVERSE);
  }
}
