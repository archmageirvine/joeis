package irvine.oeis.a301;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A301618 Least k &gt; n such that gcd(k+1,n+1) &gt; gcd(k,n) &gt; 1.
 * @author Gregory Morse
 */
public class A301618 extends LambdaSequence {

  /** Construct the sequence. */
  public A301618() {
    super(2, n -> {
      for (long k = n + 1; true; ++k) {
        final long g = Functions.GCD.l(k, n);
        if (g > 1 && Functions.GCD.l(k + 1, n + 1) > g) {
          return Z.valueOf(k);
        }
      }
    });
  }
}
