package irvine.oeis.a340;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A340769 The third-smallest divisor of n-th square number, n&gt;1.
 * @author Gregory Morse
 */
public class A340769 extends LambdaSequence {

  /** Construct the sequence. */
  public A340769() {
    super(2, n -> Jaguar.factor(Z.valueOf(n).square()).divisorsSorted()[2]);
  }
}
