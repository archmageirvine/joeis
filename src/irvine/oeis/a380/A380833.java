package irvine.oeis.a380;

import irvine.math.LongUtils;
import irvine.math.z.Integers;
import irvine.oeis.LambdaSequence;

/**
 * A380833 a(n) is the number of divisors d of n satisfying (-d)^n mod n = d.
 * @author Gregory Morse
 */
public class A380833 extends LambdaSequence {

  /** Construct the sequence. */
  public A380833() {
    super(1, n -> Integers.SINGLETON.countdiv(n, d -> LongUtils.modPow(n - d, n, n) == d));
  }
}
