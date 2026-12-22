package irvine.oeis.a249;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.PascalRowFactorialDivisibility;
import irvine.oeis.RecordPositionSequence;

/**
 * A249432 Positions of records in A249431.
 * @author Gregory Morse
 */
public class A249432 extends RecordPositionSequence {

  /** Construct the sequence. */
  public A249432() {
    super(1, new LambdaSequence(0,
            n -> Z.valueOf(PascalRowFactorialDivisibility.largestFactorial(n) - n)), 0, false);
  }
}
