package irvine.oeis.a251;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.EratosthenesSieveArray;
import irvine.oeis.LambdaSequence;

/**
 * A251717 a(n) = smallest positive integer k such that A083221(k, n) has at most two prime factors (is a prime or semiprime).
 * semiprime).
 * @author Gregory Morse
 */
public class A251717 extends LambdaSequence {

  /** Construct the sequence. */
  public A251717() {
    this(new EratosthenesSieveArray());
  }

  private A251717(final EratosthenesSieveArray eratosthenes) {
    super(1, n -> {
      final int column = Math.toIntExact(n);
      for (int row = 1; ; ++row) {
        if (Functions.BIG_OMEGA.l(eratosthenes.a(row, column)) <= 2) {
          return Z.valueOf(row);
        }
      }
    });
  }
}
