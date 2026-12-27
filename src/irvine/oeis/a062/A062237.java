package irvine.oeis.a062;

import java.util.TreeSet;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A062237 Numbers k which are (sum of digits of k) concatenated with (product of digits of k).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A062237 extends FiniteSequence {

  private static final Z LIMIT = Z.valueOf(9).pow(87);

  private static final int[] PRIMES = {2, 3, 5, 7};

  private static void search(final TreeSet<Z> values, final Z product, final int start) {
    check(values, product);
    for (int i = start; i < PRIMES.length; ++i) {
      // A suffix ending in zero would imply a zero product.
      if (PRIMES[i] != 5 || product.isOdd()) {
        final Z next = product.multiply(PRIMES[i]);
        if (next.compareTo(LIMIT) <= 0) {
          search(values, next, i);
        }
      }
    }
  }

  private static void check(final TreeSet<Z> values, final Z product) {
    // Reject impossible factors among the last nine digits before
    // converting a potentially large product to decimal.
    if (product.compareTo(1000000000L) >= 0) {
      long t = product.mod(1000000000L);
      for (int i = 0; i < 9; ++i) {
        final int d = (int) (t % 10);
        if (d == 0 || (product.isOdd() ? (d & 1) == 0 : d == 5)) {
          return;
        }
        t /= 10;
      }
    }
    final String suffix = product.toString();
    if (suffix.indexOf('0') < 0) {
      final int sum = Functions.DIGIT_SUM.i(product);
      final Z p = Functions.DIGIT_PRODUCT.z(product);
      for (int s = sum + 1; s <= sum + 27; ++s) {
        if (s == sum + Functions.DIGIT_SUM.i(s) && product.equals(p.multiply(Functions.DIGIT_PRODUCT.i(s)))) {
          values.add(new Z(s + suffix));
        }
      }
    }
  }

  /** Construct the sequence. */
  public A062237() {
    super(1, FINITE, new Z[0]);
    // Product zero forces k = 10*s, with s equal to its own digit sum.
    for (int d = 0; d < 10; ++d) {
      add(Z.valueOf(10L * d));
    }
    final TreeSet<Z> values = new TreeSet<>();
    // At most 87 digits (Wilson's bound in the OEIS). The nonzero
    // product is 7-smooth; s = digitSum(s) + digitSum(product)
    // implies that it is also a multiple of 9.
    search(values, Z.valueOf(9), 0);
    for (final Z n : values) {
      add(n);
    }
  }
}
