package irvine.oeis.a264;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A264105 a(n) = smallest k such that n divides Sum_{i=1..k} Fibonacci(i).
 * @author Gregory Morse
 */
public class A264105 extends LambdaSequence {

  /** Construct the sequence. */
  public A264105() {
    super(1, n -> {
      long a = 1;
      long b = 1;
      long k = 0;
      do {
        final long c = (a + b) % n;
        a = b;
        b = c;
        ++k;
      } while (b != 1 % n);
      return Z.valueOf(k);
    });
  }
}
