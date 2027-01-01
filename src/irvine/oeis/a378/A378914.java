package irvine.oeis.a378;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A378914 Smallest positive m such that sigma(m) does not divide n, where sigma is the sum-of-divisors function (A000203).
 * @author Gregory Morse
 */
public class A378914 extends LambdaSequence {

  /** Construct the sequence. */
  public A378914() {
    super(1, n -> {
      long k = 1;
      while (n % Functions.SIGMA1.l(k) == 0) {
        ++k;
      }
      return Z.valueOf(k);
    });
  }
}
