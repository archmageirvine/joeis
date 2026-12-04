package irvine.oeis.a399;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A399993 Least middle term of an arithmetic progression of three squares that each have exactly 6*n-3 divisors.
 * @author Sean A. Irvine
 */
public class A399993 extends Sequence1 {

  // After Sajid Hussain

  private static final class Factor {
    private final long mPrime;
    private final int mExponent;

    private Factor(final long p, final int e) {
      mPrime = p;
      mExponent = e;
    }
  }

  private static final class Pair {
    private final Z mA;
    private final Z mB;

    private Pair(final Z a, final Z b) {
      mA = a;
      mB = b;
    }

    private Pair multiply(final Pair other) {
      return new Pair(mA.multiply(other.mA).subtract(mB.multiply(other.mB)),
        mA.multiply(other.mB).add(mB.multiply(other.mA)));
    }

    @Override
    public int hashCode() {
      return 31 * mA.hashCode() + mB.hashCode();
    }

    @Override
    public boolean equals(final Object obj) {
      if (!(obj instanceof Pair)) {
        return false;
      }
      final Pair other = (Pair) obj;
      return mA.equals(other.mA) && mB.equals(other.mB);
    }
  }

  private static final class Candidate implements Comparable<Candidate> {
    private final Z mY;
    private final List<Factor> mFactors;

    private Candidate(final Z y, final List<Factor> factors) {
      mY = y;
      mFactors = factors;
    }

    @Override
    public int compareTo(final Candidate other) {
      return mY.compareTo(other.mY);
    }
  }

  private int mN = 0;

  /**
   * Generate all exponent patterns whose odd factors have product D.
   * @param d required product
   * @param lo minimum odd factor
   * @param pattern current pattern
   * @param result resulting patterns
   */
  private static void exponentPatterns(final int d, final int lo,                                       final List<Integer> pattern,                                       final Set<List<Integer>> result) {
    if (d == 1) {
      final List<Integer> p = new ArrayList<>(pattern);
      Collections.sort(p, Collections.reverseOrder());
      result.add(p);
      return;
    }
    for (int q = lo; q <= d; q += 2) {
      if (d % q == 0) {
        pattern.add((q - 1) / 2);
        exponentPatterns(d / q, q, pattern, result);
        pattern.remove(pattern.size() - 1);
      }
    }
  }

  private static List<List<Integer>> exponentPatterns(final int d) {
    final Set<List<Integer>> result = new HashSet<>();
    exponentPatterns(d, 3, new ArrayList<>(), result);
    final List<List<Integer>> sorted = new ArrayList<>(result);
    sorted.sort((a, b) -> {
      for (int k = 0; k < Math.min(a.size(), b.size()); ++k) {
        final int c = Integer.compare(b.get(k), a.get(k));
        if (c != 0) {
          return c;
        }
      }
      return Integer.compare(a.size(), b.size());
    });
    return sorted;
  }

  /**
   * Compute the upper bound 13*m.
   * @param n sequence index
   * @return upper bound
   */
  private static Z upperBound(final int n) {
    final List<List<Integer>> patterns = exponentPatterns(2 * n - 1);
    int maxLength = 0;
    for (final List<Integer> p : patterns) {
      maxLength = Math.max(maxLength, p.size());
    }

    final List<Long> primes = new ArrayList<>();
    long p = 2;
    while (primes.size() < maxLength) {
      if (p != 7 && p != 13 && p != 17) {
        primes.add(p);
      }
      p = Functions.NEXT_PRIME.l(p);
    }

    Z best = null;
    for (final List<Integer> pattern : patterns) {
      Z m = Z.ONE;
      for (int k = 0; k < pattern.size(); ++k) {
        m = m.multiply(Z.valueOf(primes.get(k)).pow(pattern.get(k)));
      }
      if (best == null || m.compareTo(best) < 0) {
        best = m;
      }
    }
    return best.multiply(13);
  }

  /**
   * Enumerate candidate y values and their factorizations.
   * @param pattern exponent pattern
   * @param index current position
   * @param value current product
   * @param factors current factorization
   * @param bound maximum y
   * @param result candidates
   */
  private static void rootsRec(final List<Integer> pattern,                               final int index,                               final Z value,                               final List<Factor> factors,                               final Z bound,                               final List<Candidate> result) {
    final int e = pattern.get(index);
    final long lo;
    if (index > 0 && pattern.get(index - 1) == e) {
      lo = factors.get(index - 1).mPrime + 1;
    } else {
      lo = 2;
    }

    long p = lo == 2 ? 2 : Functions.NEXT_PRIME.l(lo - 1);
    while (true) {
      final Z term = value.multiply(Z.valueOf(p).pow(e));
      if (term.compareTo(bound) > 0) {
        break;
      }
      boolean distinct = true;
      for (final Factor f : factors) {
        if (f.mPrime == p) {
          distinct = false;
          break;
        }
      }
      if (distinct) {
        factors.add(new Factor(p, e));
        if (index == pattern.size() - 1) {
          result.add(new Candidate(term, new ArrayList<>(factors)));
        } else {
          rootsRec(pattern, index + 1, term, factors, bound, result);
        }
        factors.remove(factors.size() - 1);
      }
      p = Functions.NEXT_PRIME.l(p);
    }
  }

  private static List<Candidate> rootsWithTau(final int d, final Z bound) {
    final List<Candidate> result = new ArrayList<>();
    for (final List<Integer> pattern : exponentPatterns(d)) {
      rootsRec(pattern, 0, Z.ONE, new ArrayList<>(), bound, result);
    }
    Collections.sort(result);
    return result;
  }

  /**
   * Modular exponentiation using arbitrary-precision intermediate products.
   * @param base base
   * @param exponent exponent
   * @param modulus modulus
   * @return residue
   */
  private static long modPow(final long base, final long exponent, final long modulus) {
    Z a = Z.valueOf(base);
    Z r = Z.ONE;
    final Z m = Z.valueOf(modulus);
    long e = exponent;
    while (e > 0) {
      if ((e & 1) != 0) {
        r = r.multiply(a).mod(m);
      }
      a = a.square().mod(m);
      e >>>= 1;
    }
    return r.longValue();
  }

  /**
   * Find a Gaussian prime representation of p.
   * @param p prime congruent to 1 modulo 4
   * @return Gaussian prime
   */
  private static Pair gaussianPrime(final long p) {
    long z = 2;
    while (modPow(z, (p - 1) / 2, p) != p - 1) {
      ++z;
    }
    long a = p;
    long b = modPow(z, (p - 1) / 4, p);
    while (b > p / b) {
      final long t = b;
      b = a % b;
      a = t;
    }
    final Z x = Z.valueOf(b);
    return new Pair(x, Z.valueOf(p).subtract(x.square()).sqrt());
  }

  /**
   * Generate all nonzero two-square representations of y^2.
   * @param factors factorization of y
   * @return representations (u,v)
   */
  private static Set<Pair> twoSquareReps(final List<Factor> factors) {
    Set<Pair> acc = new HashSet<>();
    acc.add(new Pair(Z.ONE, Z.ZERO));
    for (final Factor f : factors) {
      final long p = f.mPrime;
      final int e = f.mExponent;
      if (p % 4 == 1) {
        final Pair g = gaussianPrime(p);
        final Pair gc = new Pair(g.mA, g.mB.negate());
        final List<Pair> pw = new ArrayList<>();
        final List<Pair> pwc = new ArrayList<>();
        pw.add(new Pair(Z.ONE, Z.ZERO));
        pwc.add(new Pair(Z.ONE, Z.ZERO));
        for (int k = 0; k < 2 * e; ++k) {
          pw.add(pw.get(k).multiply(g));
          pwc.add(pwc.get(k).multiply(gc));
        }
        final List<Pair> opts = new ArrayList<>();
        for (int k = 0; k <= 2 * e; ++k) {
          opts.add(pw.get(k).multiply(pwc.get(2 * e - k)));
        }
        final Set<Pair> next = new HashSet<>();
        for (final Pair a : acc) {
          for (final Pair o : opts) {
            next.add(a.multiply(o));
          }
        }
        acc = next;
      } else {
        final Z scale = Z.valueOf(p).pow(e);
        final Set<Pair> next = new HashSet<>();
        for (final Pair a : acc) {
          next.add(new Pair(a.mA.multiply(scale), a.mB.multiply(scale)));
        }
        acc = next;
      }
    }
    final Set<Pair> result = new HashSet<>();
    for (final Pair a : acc) {
      final Z u = a.mA.abs();
      final Z v = a.mB.abs();
      if (!u.isZero() && !v.isZero()) {
        result.add(u.compareTo(v) <= 0 ? new Pair(u, v) : new Pair(v, u));
      }
    }
    return result;
  }

  /**
   * Compute the divisor count of r^2 from the factorization of r.
   * @param r positive integer
   * @return number of divisors of r^2
   */
  private static Z tauOfSquare(final Z r) {
    return Jaguar.factor(r).square().sigma0();
  }

  @Override
  public Z next() {
    ++mN;
    final int d = 6 * mN - 3;
    final Z bound = upperBound(mN);
    for (final Candidate candidate : rootsWithTau(d, bound)) {
      for (final Pair rep : twoSquareReps(candidate.mFactors)) {
        final Z u = rep.mA;
        final Z v = rep.mB;
        if (u.compareTo(v) < 0) {
          final Z x = v.subtract(u);
          final Z z = v.add(u);
          if (tauOfSquare(x).equals(Z.valueOf(d))
            && tauOfSquare(z).equals(Z.valueOf(d))) {
            return candidate.mY.square();
          }
        }
      }
    }
    throw new ArithmeticException("No solution found for n=" + mN);
  }
}
