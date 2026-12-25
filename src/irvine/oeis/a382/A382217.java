package irvine.oeis.a382;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.FactorialDigitArithmetic;

/**
 * A382217 a(n) is the least k &gt; 0 such that the factorial base expansion of n starts with that of k.
 * @author Gregory Morse
 */
public class A382217 extends LambdaSequence {

  /** Construct the sequence. */
  public A382217() {
    super(1, n -> FactorialDigitArithmetic.shortestPrefix(Z.valueOf(n), false));
  }
}
