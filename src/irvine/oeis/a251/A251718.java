package irvine.oeis.a251;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.EratosthenesSieveArray;
import irvine.oeis.LambdaSequence;

/**
 * A251718 a(n) = smallest positive integer k such that both A083221(k, n) and A083221(k+1, n) have at most two prime factors (are primes or semiprimes).
 * prime factors (are primes or semiprimes).
 * @author Gregory Morse
 */
public class A251718 extends LambdaSequence {

  /** Construct the sequence. */
  public A251718() {
    this(new EratosthenesSieveArray());
  }

  private A251718(final EratosthenesSieveArray eratosthenes) {
    super(1, n -> {
      final int column = Math.toIntExact(n);
      for (int row = 1; ; ++row) {
        if (Functions.BIG_OMEGA.l(eratosthenes.a(row, column)) <= 2
          && Functions.BIG_OMEGA.l(eratosthenes.a(row + 1, column)) <= 2) {
          return Z.valueOf(row);
        }
      }
    });
  }
}
