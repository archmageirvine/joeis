package irvine.oeis.a349;

import irvine.math.z.Integers;
import irvine.oeis.LambdaSequence;

/**
 * A349949 a(n) is the number of divisors of n that are 1 above or 1 below a divisor of either n+1 or n-1.
 * @author Gregory Morse
 */
public class A349949 extends LambdaSequence {

  /** Construct the sequence. */
  public A349949() {
    super(2, n -> Integers.SINGLETON.countdiv(n, d -> (n - 1) % (d + 1L) == 0 || (n + 1L) % (d + 1L) == 0
      || (d > 1 && ((n - 1) % (d - 1) == 0 || (n + 1L) % (d - 1) == 0))));
  }
}
