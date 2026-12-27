package irvine.oeis.a235;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A235383 Fibonacci numbers that are the product of other Fibonacci numbers.
 * @author Georg Fischer, Gregory Morse
 */
public class A235383 extends FiniteSequence {

  private static boolean isProduct(final int n, final int k) {
    for (int i = k; i >= 3; --i) {
      final int d = Functions.FIBONACCI.i(i);
      if (n % d == 0 && (n == d || isProduct(n / d, i))) {
        return true;
      }
    }
    return false;
  }

  /** Construct the sequence. */
  public A235383() {
    super(1, FINITE, new Z[0]);
    // Carmichael's primitive divisor theorem excludes indices above 12.
    for (int k = 3; k <= 12; ++k) {
      final int f = Functions.FIBONACCI.i(k);
      if (isProduct(f, k - 1)) {
        add(Z.valueOf(f));
      }
    }
  }
}
