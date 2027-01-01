package irvine.oeis.a214;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A214920 a(n) is the least m &gt; 0 such that Fibonacci(n-m) divides Lucas(n+m).
 * @author Gregory Morse
 */
public class A214920 extends LambdaSequence {

  /** Construct the sequence. */
  public A214920() {
    super(2, n -> {
      // F(d) divides L(t) only if it divides F(2t) = F(t)L(t).
      for (long m = 1; ; ++m) {
        final long d = n - m;
        if (d <= 2 || (4 * n % d == 0 && Functions.LUCAS.z(n + m).mod(Functions.FIBONACCI.z(d)).isZero())) {
          return Z.valueOf(m);
        }
      }
    });
  }
}
