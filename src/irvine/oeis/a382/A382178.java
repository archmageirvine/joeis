package irvine.oeis.a382;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.FactorialDigitArithmetic;

/**
 * A382178 a(n) is the least k &gt; 1 such that the factorial base expansion of k*n starts with that of n.
 * @author Gregory Morse
 */
public class A382178 extends LambdaSequence {

  /** Construct the sequence. */
  public A382178() {
    super(0, n -> FactorialDigitArithmetic.prefixMultiplier(Z.valueOf(n), false));
  }
}
