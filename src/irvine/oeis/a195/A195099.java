package irvine.oeis.a195;

import irvine.math.z.Z;
import irvine.oeis.InsertionFractalSequence;
import irvine.oeis.LambdaSequence;

/**
 * A195099 Inverse permutation of A195098; every positive integer occurs exactly once.
 * @author Gregory Morse
 */
public class A195099 extends InsertionFractalSequence {

  /** Construct the sequence. */
  public A195099() {
    super(new LambdaSequence(1, k -> Z.valueOf(1 + 3 * k / 4)), Mode.INVERSE);
  }
}
