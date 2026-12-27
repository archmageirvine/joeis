package irvine.oeis.a081;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a000.A000043;

/**
 * A081357 Sublime numbers, numbers for which the number of divisors and the sum of the divisors are both perfect.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A081357 extends LambdaSequence {

  private static final int BITS = 256;

  // Below 2^256 both perfect numbers are even by the odd perfect number
  // bound of Ochem and Rao. Write M(t) = 2^t - 1. If sigma = 2^(q-1) M(q),
  // exactly one prime power p^e contributes M(q). All other factors are
  // distinct Mersenne primes. No odd prime can have odd exponent e > 1:
  // 4 | e+1 gives the forbidden odd factor (p^2+1)/2 = 1 mod 4;
  // e+1 = 2m with odd m > 1 gives two nontrivial odd factors
  // (p^m-1)/(p-1) and (p^m+1)/(p+1). For p = 2 we have e = q-1.
  // Thus tau = 2^(r-1) M(r) forces e+1 = M(r) with r-1 other factors.
  private static Z[] terms() {
    final List<Integer> exponents = new ArrayList<>();
    final A000043 mersenne = new A000043();
    for (int q = mersenne.next().intValueExact(); q <= BITS; q = mersenne.next().intValueExact()) {
      exponents.add(q);
    }
    final Set<Z> result = new TreeSet<>();
    for (final int q : exponents) {
      final Z target = Z.ONE.shiftLeft(q).subtract(1);
      for (final int r : exponents) {
        if (r >= 9 || (1 << r) - 2 >= q) {
          break;
        }
        // p^e < sigma(p^e) = M(q) < (p+1)^e.
        final int e = (1 << r) - 2;
        final Z p = target.root(e);
        if (p.pow(e + 1).subtract(1).equals(target.multiply(p.subtract(1))) && p.isPrime()) {
          search(result, exponents, 0, r - 1, q - 1, p.pow(e));
        }
      }
    }
    return result.toArray(new Z[0]);
  }

  private static void search(final Set<Z> result, final List<Integer> exponents, final int start, final int count, final int sum, final Z product) {
    if (count == 0) {
      if (sum == 0 && product.bitLength() <= BITS) {
        result.add(product);
      }
      return;
    }
    for (int k = start; k < exponents.size() && exponents.get(k) <= sum; ++k) {
      final int t = exponents.get(k);
      final Z prime = Z.ONE.shiftLeft(t).subtract(1);
      if (!product.mod(prime).isZero()) {
        search(result, exponents, k + 1, count - 1, sum - t, product.multiply(prime));
      }
    }
  }

  /** Construct the sequence. */
  public A081357() {
    super(1, n -> {
      throw new UnsupportedOperationException("no further terms known");
    }, terms());
  }
}
