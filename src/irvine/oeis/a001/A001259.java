package irvine.oeis.a001;

import java.util.ArrayList;
import java.util.List;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A001259 A sequence of sorted odd primes 3 = p_1 &lt; p_2 &lt; ... &lt; p_m such that p_i-2 divides the product p_1*p_2*...*p_(i-1) of the earlier primes and each prime factor of p_i-1 is a prime factor of twice the product.
 * @author Sean A. Irvine
 * @author Gregory Morse
 */
public class A001259 extends FiniteSequence {

  private static boolean smooth(final List<Long> terms, final int used, final Z n) {
    Z odd = n.makeOdd();
    for (int j = 0; j < terms.size(); ++j) {
      // A divisor of the subset product cannot divide its successor.
      if ((used & (1 << j)) != 0) {
        continue;
      }
      final long p = terms.get(j);
      if (odd.equals(Z.ONE)) {
        return true;
      }
      while (odd.mod(p) == 0) {
        odd = odd.divide(p);
      }
    }
    return odd.equals(Z.ONE);
  }

  // Every divisor of the squarefree product is a subset product. Search in
  // increasing index order, pruning branches that cannot improve the minimum.
  private static long search(final Fast prime, final List<Long> terms, final int start, final int used, final Z product, final long bound) {
    long best = bound;
    if (terms.isEmpty() || product.compareTo(terms.get(terms.size() - 1) - 2) > 0) {
      final long residue = product.mod(105) + 2;
      if ((product.compareTo(5) <= 0 || (residue % 3 != 0 && residue % 5 != 0 && residue % 7 != 0)) && smooth(terms, used, product.add(1))) {
        final long candidate = product.add(2).longValueExact();
        if (prime.isPrime(candidate)) {
          return candidate;
        }
      }
    }
    for (int j = start; j < terms.size(); ++j) {
      final Z next = product.multiply(terms.get(j));
      if (best != Long.MAX_VALUE && next.compareTo(best - 2) >= 0) {
        break;
      }
      best = search(prime, terms, j + 1, used | (1 << j), next, best);
    }
    return best;
  }

  /** Construct the sequence. */
  public A001259() {
    super(1, FINITE, new Z[0]);
    final Fast prime = new Fast();
    final List<Long> terms = new ArrayList<>();
    while (true) {
      final long p = search(prime, terms, 0, 0, Z.ONE, Long.MAX_VALUE);
      if (p == Long.MAX_VALUE) {
        return;
      }
      terms.add(p);
      add(Z.valueOf(p));
    }
  }
}
