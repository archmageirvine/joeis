package irvine.oeis.a382;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.FactorialDigitArithmetic;

/**
 * A382184 a(n) is the least k &gt;= 0 such that the factorial base expansion of n starts with that of k while the remaining digits are zeros.
 * @author Gregory Morse
 */
public class A382184 extends LambdaSequence {

  /** Construct the sequence. */
  public A382184() {
    super(0, n -> FactorialDigitArithmetic.shortestPrefix(Z.valueOf(n), true));
  }
}
