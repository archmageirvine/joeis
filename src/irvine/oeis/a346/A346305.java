package irvine.oeis.a346;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.base.BinaryWordPositionSequence;

/**
 * A346305 Positions of words in A076478 that start with 1 and end with 1.
 * @author Gregory Morse
 */
public class A346305 extends BinaryWordPositionSequence {

  /** Construct the sequence. */
  public A346305() {
    super(new LambdaSequence(1, k -> Z.valueOf(k + 1)), Condition.ONE_TO_ONE);
  }
}
