package irvine.oeis.a393;

import irvine.factor.util.PrimorialFactors;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A393062 a(n) = A276085(LCM_{d|n} A276086(d)), where LCM is the least common multiple, A276086 is the primorial base exp-function, and A276085 is its left inverse.
 * base exp-function, and A276085 is its left inverse.
 * @author Gregory Morse
 */
public class A393062 extends LambdaSequence {

  /** Construct the sequence. */
  public A393062() {
    super(1, n -> PrimorialFactors.divisorDigitMaximum(Z.valueOf(n), false));
  }
}
