package irvine.oeis.a372;

import irvine.math.LongUtils;
import irvine.math.z.Integers;
import irvine.oeis.LambdaSequence;

/**
 * A372772 a(n) is the number of divisors d of n such that d^n mod n = k, where k is also a divisor of n.
 * @author Gregory Morse
 */
public class A372772 extends LambdaSequence {

  /** Construct the sequence. */
  public A372772() {
    super(1, n -> Integers.SINGLETON.countdiv(n, d -> {
      final long k = LongUtils.modPow(d, n, n);
      return k != 0 && n % k == 0;
    }));
  }
}
