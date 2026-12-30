package irvine.oeis.a327;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A327703 a(n) = (binomial(n,floor(n/2)))/(greatest common divisor of all numbers in n-th row of Pascal's triangle excluding 1 and n).
 * @author Gregory Morse
 */
public class A327703 extends LambdaSequence {

  /** Construct the sequence. */
  public A327703() {
    super(4, n -> {
      Z gcd = Z.ZERO;
      for (long j = 2; j <= n / 2; ++j) {
        gcd = gcd.gcd(Binomial.binomial(n, j));
      }
      return Binomial.binomial(n, n / 2).divide(gcd);
    });
  }
}
