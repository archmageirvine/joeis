package irvine.oeis.a214;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A214962 a(n) is the least m &gt; 0 such that Fibonacci(n-m) divides Fibonacci(2n+2m).
 * @author Gregory Morse
 */
public class A214962 extends LambdaSequence {

  /** Construct the sequence. */
  public A214962() {
    super(2, n -> {
      // F(d) divides F(4n - 2d) for d > 2 exactly when d divides 4n.
      for (long m = 1; ; ++m) {
        final long d = n - m;
        if (d <= 2 || 4 * n % d == 0) {
          return Z.valueOf(m);
        }
      }
    });
  }
}
