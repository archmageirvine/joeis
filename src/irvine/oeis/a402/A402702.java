package irvine.oeis.a402;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A402702 Numbers k such that there is a unit group (Z[w]/I)* of order k in every quadratic integer ring Z[w], where I is a nonzero ideal which is not necessarily principal.
 * @author Sean A. Irvine
 */
public class A402702 extends Sequence1 {

  // After Miles Englezou

  private long mN = 0;

  /**
   * Generate the local factors for a prime.
   * @param p prime
   * @param k target number
   * @param ram whether ramified factors are used
   * @return local factors
   */
  private Set<Long> localFactors(final long p, final long k, final boolean ram) {
    final Set<Long> v = new HashSet<>();
    v.add(1L);
    long t = ram ? p - 1 : p * p - 1;
    while (t <= k && k % t == 0) {
      v.add(t);
      if (t > k / (ram ? p : p * p)) {
        break;
      }
      t *= ram ? p : p * p;
    }
    return v;
  }

  /**
   * Extend a set of possible products.
   * @param s current products
   * @param f local factors
   * @param k target
   * @return extended products
   */
  private Set<Long> extend(final Set<Long> s, final Set<Long> f, final long k) {
    final Set<Long> v = new HashSet<>();
    for (final long a : s) {
      for (final long b : f) {
        if (a <= k / b) {
          final long t = a * b;
          if (k % t == 0) {
            v.add(t);
          }
        }
      }
    }
    return v;
  }

  /**
   * Test whether a bad pattern exists.
   * @param primes primes to process
   * @param i current prime index
   * @param s current products
   * @param k target
   * @return true if a bad pattern exists
   */
  private boolean badPattern(final List<Long> primes, final int i, final Set<Long> s, final long k) {
    if (s.contains(k)) {
      return false;
    }
    if (i >= primes.size()) {
      return true;
    }

    final long p = primes.get(i);
    final Set<Long> a = extend(s, localFactors(p, k, true), k);
    if (badPattern(primes, i + 1, a, k)) {
      return true;
    }

    final Set<Long> b = extend(s, localFactors(p, k, false), k);
    return badPattern(primes, i + 1, b, k);
  }

  /**
   * Test the universal condition.
   * @param k target
   * @return true if universal
   */
  private boolean universal(final long k) {
    if (k == 1) {
      return true;
    }
    if (k < 1 || (k & 1) != 0) {
      return false;
    }

    final List<Long> primes = new ArrayList<>();
    for (long p = 2; p <= k + 1; ++p) {
      if (Predicates.PRIME.is(p) && k % (p - 1) == 0) {
        primes.add(p);
      }
    }
    return !badPattern(primes, 0, Set.of(1L), k);
  }

  @Override
  public Z next() {
    if (mN == 0) {
      mN = 24;
      return Z.ONE;
    }
    while (true) {
      mN += 24;
      if (universal(mN)) {
        return Z.valueOf(mN);
      }
    }
  }
}
