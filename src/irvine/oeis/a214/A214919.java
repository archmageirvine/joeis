package irvine.oeis.a214;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A214919 a(n) is the least m &gt; 0 such that Lucas(n-m) divides Fibonacci(n+m).
 * @author Gregory Morse
 */
public class A214919 extends LambdaSequence {

  /** Construct the sequence. */
  public A214919() {
    super(2, n -> {
      // The rank of apparition of L(d) is 2d for d > 1.
      for (long m = 1; ; ++m) {
        final long d = n - m;
        if (d == 1 || (n + m) % (2 * d) == 0) {
          return Z.valueOf(m);
        }
      }
    });
  }
}
