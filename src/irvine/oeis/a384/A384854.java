package irvine.oeis.a384;

import irvine.math.LongUtils;
import irvine.math.z.Integers;
import irvine.oeis.LambdaSequence;

/**
 * A384854 The number of divisors d of n such that (-d)^d == d (mod n).
 * @author Gregory Morse
 */
public class A384854 extends LambdaSequence {

  /** Construct the sequence. */
  public A384854() {
    super(1, n -> Integers.SINGLETON.countdiv(n, d -> LongUtils.modPow(n - d, d, n) == d % n));
  }
}
