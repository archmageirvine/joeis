package irvine.oeis.a382;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.FactorialDigitArithmetic;

/**
 * A382177 a(n) is the least k &gt; 1 such that the factorial base expansion of k*n starts with that of n while the remaining digits are zeros.
 * @author Gregory Morse
 */
public class A382177 extends LambdaSequence {

  /** Construct the sequence. */
  public A382177() {
    super(0, n -> FactorialDigitArithmetic.prefixMultiplier(Z.valueOf(n), true));
  }
}
