package irvine.oeis.a377;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.FactorialDigitArithmetic;

/**
 * A377384 a(n) is the number of iterations that n requires to reach a noninteger or a factorial number under the map x -&gt; x / f(x), where f(k) = A034968(k) is the sum of digits in the factorial-base representation of k; a(n) = 0 if n is a factorial number.
 * @author Gregory Morse
 */
public class A377384 extends LambdaSequence {

  /** Construct the sequence. */
  public A377384() {
    super(1, n -> entry(n));
  }

  private static Z entry(final long n) {

    long x = n;
    long steps = 0;
    while (true) {
      final long sum = FactorialDigitArithmetic.sum(Z.valueOf(x));
      if (sum == 1) {
        return Z.valueOf(steps);
      }
      if (x % sum != 0) {
        return Z.valueOf(steps + 1);
      }
      x /= sum;
      ++steps;
    }
  }
}
