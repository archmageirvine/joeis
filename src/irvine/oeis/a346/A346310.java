package irvine.oeis.a346;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.base.BinaryWordPositionSequence;

/**
 * A346310 Positions of words in A076478 such that #0's - #1's is even.
 * @author Gregory Morse
 */
public class A346310 extends BinaryWordPositionSequence {

  /** Construct the sequence. */
  public A346310() {
    super(new LambdaSequence(1, k -> Z.valueOf(k + 1)), Condition.EVEN_BALANCE);
  }
}
