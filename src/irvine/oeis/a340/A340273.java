package irvine.oeis.a340;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A340273 a(n) is the number of divisors d of n such that phi(n)/phi(lpf(n)) mod phi(n)/phi(d) = 0, where phi is Euler's totient function (A000010), and lpf(n) is the least prime factor of n (A020639).
 * @author Gregory Morse
 */
public class A340273 extends LambdaSequence {

  /** Construct the sequence. */
  public A340273() {
    super(1, n -> {
      final long m = n == 1 ? 1 : Functions.LPF.l(n) - 1;
      long count = 0;
      for (final Z d : Jaguar.factor(n).divisors()) {
        if (Functions.PHI.l(d) % m == 0) {
          ++count;
        }
      }
      return Z.valueOf(count);
    });
  }
}
