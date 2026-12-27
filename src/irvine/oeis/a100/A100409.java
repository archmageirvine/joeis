package irvine.oeis.a100;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A100409 Numbers m such that m is d_1*d_2*...*d_k-th composite number (m=A002808(d_1*d_2*...*d_k)) where d_1 d_2 ... d_k is the decimal expansion of m.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A100409 extends FiniteSequence {

  /** Construct the sequence. */
  public A100409() {
    super(1, FINITE, new Z[0]);
    final Fast prime = new Fast();
    int index = 0;
    // For m >= 10000 the digit product is <= (9/10)^4*m, but the
    // composites divisible by 2 or 3 alone number at least 2*m/3 - 4.
    for (int m = 4; m < 10000; ++m) {
      if (!prime.isPrime(m) && Functions.DIGIT_PRODUCT.l(m) == ++index) {
        add(Z.valueOf(m));
      }
    }
  }
}
