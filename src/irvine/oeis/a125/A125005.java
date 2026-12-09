package irvine.oeis.a125;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A125005 Numbers of orders of nontrivial positive magic-squares with magic sum n. A nontrivial positive magic square is a k-by-k array of consecutive positive integers (not necessarily including 1) such that all rows, all columns and the two diagonals each add up to the same constant (the "magic sum"), with the additional restriction that k (the "order") is greater than 1.
 * @author Gregory Morse
 */
public class A125005 extends LambdaSequence {

  static Z count(final long n) {
    if (n == 0) {
      return Z.ZERO;
    }
    final Z twice = Z.valueOf(n).multiply2();
    long count = 0;
    for (final Z k : Jaguar.factor(twice).divisors()) {
      // For consecutive entries starting at s, 2n/k = 2s + k^2 - 1.
      // A normal magic square exists for every order k >= 3.
      if (k.compareTo(Z.THREE) >= 0) {
        final Z start = twice.divide(k).subtract(k.square()).add(1);
        if (start.signum() > 0 && start.isEven()) {
          ++count;
        }
      }
    }
    return Z.valueOf(count);
  }

  /** Construct the sequence. */
  public A125005() {
    super(1, A125005::count);
  }
}
