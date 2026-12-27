package irvine.oeis.a337;

import java.util.TreeSet;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A337230 Numbers that are a divisor of the product of the digits of its divisors.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A337230 extends FiniteSequence {

  /** Construct the sequence. */
  public A337230() {
    super(1, FINITE, new int[0]);
    // Only 7-smooth numbers can divide a nonzero digit product.
    // A divisor containing a zero eliminates every multiple as well.
    final TreeSet<Long> candidates = new TreeSet<>();
    candidates.add(1L);
    while (!candidates.isEmpty()) {
      final long n = candidates.pollFirst();
      long remaining = n;
      for (final Z d : Jaguar.factor(n).divisorsSorted()) {
        final long product = Functions.DIGIT_PRODUCT.l(d);
        if (product == 0) {
          remaining = 0;
          break;
        }
        remaining /= Functions.GCD.l(remaining, product);
      }
      if (remaining == 1) {
        add(Z.valueOf(n));
      }
      if (remaining != 0) {
        for (final int p : new int[] {2, 3, 5, 7}) {
          candidates.add(n * p);
        }
      }
    }
  }
}
