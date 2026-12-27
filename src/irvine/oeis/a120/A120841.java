package irvine.oeis.a120;

import irvine.math.function.Function1;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A120841 a(n) = the n-th positive integer which is coprime to the number of positive divisors of n.
 * @author Gregory Morse
 */
public class A120841 extends LambdaSequence {

  protected A120841(final Function1 f) {
    super(1, n -> {
      final Z m = f.z(n);
      long k = 0;
      for (long j = 0; j < n; ++j) {
        do {
          ++k;
        } while (!Z.ONE.equals(m.gcd(Z.valueOf(k))));
      }
      return Z.valueOf(k);
    });
  }

  /** Construct the sequence. */
  public A120841() {
    this(Functions.SIGMA0);
  }
}
