package irvine.oeis.a346;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.base.BinaryWordPositionSequence;

/**
 * A346309 Positions of words in A076478 such that number of 0's - number of 1's is odd.
 * @author Gregory Morse
 */
public class A346309 extends BinaryWordPositionSequence {

  /** Construct the sequence. */
  public A346309() {
    super(new LambdaSequence(1, k -> Z.valueOf(k + 1)), Condition.ODD_BALANCE);
  }
}
