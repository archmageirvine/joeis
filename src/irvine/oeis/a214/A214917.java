package irvine.oeis.a214;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A214917 a(n) is the least m &gt; 0 such that Fibonacci(n-m) divides Fibonacci(n+1+m).
 * @author Gregory Morse
 */
public class A214917 extends LambdaSequence {

  /** Construct the sequence. */
  public A214917() {
    super(2, n -> {
      // F(d) divides F(t) for d > 2 exactly when d divides t.
      for (long m = 1; ; ++m) {
        final long d = n - m;
        if (d <= 2 || (2 * n + 1) % d == 0) {
          return Z.valueOf(m);
        }
      }
    });
  }
}
