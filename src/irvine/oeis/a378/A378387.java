package irvine.oeis.a378;

import irvine.math.LongUtils;
import irvine.math.z.Integers;
import irvine.oeis.LambdaSequence;

/**
 * A378387 a(n) is the number of proper divisors d of n such that (-d)^n == -d (mod n).
 * @author Gregory Morse
 */
public class A378387 extends LambdaSequence {

  /** Construct the sequence. */
  public A378387() {
    super(1, n -> Integers.SINGLETON.countdiv(n, d -> d < n && LongUtils.modPow(n - d, n, n) == n - d));
  }
}
