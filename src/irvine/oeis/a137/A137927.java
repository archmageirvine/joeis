package irvine.oeis.a137;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A137927 a(n) = the largest divisor of A000005(n) that is coprime to n. (A000005(n) = the number of positive divisors of n.).
 * @author Gregory Morse
 */
public class A137927 extends LambdaSequence {

  /** Construct the sequence. */
  public A137927() {
    super(1, n -> {
      long d = Functions.SIGMA0.l(n);
      long g;
      while ((g = Functions.GCD.l(n, d)) > 1) {
        d /= g;
      }
      return Z.valueOf(d);
    });
  }
}
