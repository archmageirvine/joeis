package irvine.oeis.prime;

import java.util.ArrayDeque;
import java.util.Set;
import java.util.TreeSet;

import irvine.factor.factor.Jaguar;
import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * Finite closures under taking prime divisors of an affine map.
 * @author Gregory Morse
 */
public class PrimeDivisorClosure extends FiniteSequence {

  private static Set<Z> orbit(final Z start, final int m, final int b, final int limit) {
    final Set<Z> seen = new TreeSet<>();
    final ArrayDeque<Z> todo = new ArrayDeque<>();
    todo.add(start);
    while (!todo.isEmpty()) {
      final Z p = todo.remove();
      if (seen.add(p)) {
        if (seen.size() > limit) {
          return null;
        }
        for (final Z q : Jaguar.factor(p.multiply(m).add(b)).toZArray()) {
          todo.add(q);
        }
      }
    }
    return seen;
  }

  private static Set<Z> minimum(final int m, final int b) {
    if (m < 1 || b < 1) {
      throw new IllegalArgumentException();
    }
    // Any closed set contains a prime. For equal parities an odd prime forces 2.
    if ((m & 1) == (b & 1)) {
      return orbit(Z.TWO, m, b, Integer.MAX_VALUE);
    }
    final Z gcd = Z.valueOf(m).gcd(Z.valueOf(b));
    if (!gcd.equals(Z.ONE)) {
      return orbit(Jaguar.factor(gcd).toZArray()[0], m, b, Integer.MAX_VALUE);
    }
    // A minimum set is strongly connected. Every member therefore divides
    // the product of all f(q) = m*q + b, leaving at least one extra prime
    // factor (the largest member maps to a composite). For least member p
    // above b*t the quotient is at most (m + b/p)^t < 3*m^t.
    final Fast primes = new Fast();
    Z u = Z.ONE;
    Z v = Z.ZERO;
    for (int t = 1; ; ++t) {
      u = u.multiply(m);
      v = v.multiply(m).add(b);
      final Z bound = u.multiply(3).sqrt().max((long) b * t);
      for (Z p = Z.TWO; p.compareTo(bound) <= 0; p = primes.nextPrime(p)) {
        final Set<Z> res = orbit(p, m, b, t);
        if (res != null) {
          return res;
        }
      }
      // Above the bound two extra factors would give a quotient at least
      // p^2. Thus only the largest member maps to a composite. All others
      // form a strictly increasing chain from p, so p divides f^t(p) = u*p + v.
      for (final Z p : Jaguar.factor(v).toZArray()) {
        if (p.compareTo(bound) > 0) {
          final Set<Z> res = orbit(p, m, b, t);
          if (res != null) {
            return res;
          }
        }
      }
    }
  }

  /**
   * Construct the sequence for a map admitting a finite closed set.
   * @param m positive multiplier
   * @param b positive constant term
   */
  public PrimeDivisorClosure(final int m, final int b) {
    super(1, FINITE, minimum(m, b).toArray(new Z[0]));
  }

  private static Z[] commonOrbit(final int m, final int b, final Z start) {
    final Set<Z> vertices = orbit(start, m, b, Integer.MAX_VALUE);
    final Set<Z> common = new TreeSet<>(vertices);
    // Each forward orbit stays inside the original finite orbit.
    for (final Z p : vertices) {
      common.retainAll(orbit(p, m, b, vertices.size()));
    }
    return common.toArray(new Z[0]);
  }

  /**
   * Construct the sequence of primes reachable from every vertex of a finite orbit.
   * @param m positive multiplier
   * @param b positive constant term
   * @param start initial prime
   */
  protected PrimeDivisorClosure(final int m, final int b, final Z start) {
    super(1, FINITE, commonOrbit(m, b, start));
  }
}
