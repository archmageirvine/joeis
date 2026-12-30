package irvine.oeis.a328;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A328478 Divide n by the largest primorial that divides it and repeat until a fixed point is reached; a(n) is the fixed point.
 * @author Gregory Morse
 */
public class A328478 extends LambdaSequence {

  /** Construct the sequence. */
  public A328478() {
    super(1, n -> {
      long m = n;
      while ((m & 1) == 0) {
        for (long p = 2; m % p == 0; p = Functions.NEXT_PRIME.l(p)) {
          m /= p;
        }
      }
      return Z.valueOf(m);
    });
  }
}
