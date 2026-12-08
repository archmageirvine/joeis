package irvine.math.polynomial;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import irvine.math.z.Z;
import irvine.util.Point;

/**
 * Counts nonzero coefficients of powers of a bivariate Laurent polynomial over F(2).
 * See <a href="https://arxiv.org/abs/1503.01796">Ekhad, Sloane and Zeilberger</a>.
 * @author Gregory Morse
 */
public final class BinaryLaurentSupport {

  private static final Set<Point> ONE = Set.of(new Point(0, 0));
  private final Set<Point> mBase;
  private final Map<Set<Point>, List<Set<Point>>> mEven = new HashMap<>();
  private final Map<Set<Point>, List<Set<Point>>> mOdd = new HashMap<>();

  /**
   * Construct the counter.
   * @param base monomial support of the polynomial to exponentiate
   */
  public BinaryLaurentSupport(final Set<Point> base) {
    mBase = Set.copyOf(base);
  }

  private Set<Point> multiply(final Set<Point> first) {
    final Set<Point> product = new HashSet<>();
    for (final Point a : first) {
      for (final Point b : mBase) {
        final Point p = new Point(Math.addExact(a.left(), b.left()), Math.addExact(a.right(), b.right()));
        if (!product.add(p)) {
          product.remove(p);
        }
      }
    }
    return product;
  }

  private static Set<Point> normalize(final Set<Point> support) {
    int x = Integer.MAX_VALUE;
    int y = Integer.MAX_VALUE;
    for (final Point p : support) {
      x = Math.min(x, p.left());
      y = Math.min(y, p.right());
    }
    final Set<Point> shifted = new HashSet<>();
    for (final Point p : support) {
      shifted.add(new Point(Math.subtractExact(p.left(), x), Math.subtractExact(p.right(), y)));
    }
    return Set.copyOf(shifted);
  }

  private static List<Set<Point>> sections(final Set<Point> support) {
    final List<Set<Point>> groups = List.of(new HashSet<>(), new HashSet<>(), new HashSet<>(), new HashSet<>());
    for (final Point p : support) {
      final int x = p.left();
      final int y = p.right();
      groups.get(2 * (x & 1) + (y & 1)).add(new Point(x >> 1, y >> 1));
    }
    final List<Set<Point>> result = new ArrayList<>();
    for (final Set<Point> p : groups) {
      if (!p.isEmpty()) {
        result.add(normalize(p));
      }
    }
    return result;
  }

  /**
   * Count the monomials of the base raised to the given power.
   * @param n nonnegative exponent
   * @return the support size
   */
  public Z count(final long n) {
    return count(n, ONE);
  }

  /**
   * Count the monomials of an initial polynomial times a power of the base.
   * @param n nonnegative exponent
   * @param initial support of the initial polynomial
   * @return the support size
   */
  public Z count(final long n, final Set<Point> initial) {
    if (n < 0) {
      throw new IllegalArgumentException("Negative power");
    }
    Map<Set<Point>, Z> weights = Map.of(normalize(initial), Z.ONE);
    for (long k = n; k != 0; k >>= 1) {
      final Map<Set<Point>, Z> next = new HashMap<>();
      for (final Map.Entry<Set<Point>, Z> e : weights.entrySet()) {
        final Set<Point> p = e.getKey();
        // Squaring doubles exponents in characteristic two. The four
        // exponent-parity sections consequently contribute independently.
        final List<Set<Point>> parts = (k & 1) == 0 ? mEven.computeIfAbsent(p, BinaryLaurentSupport::sections)
          : mOdd.computeIfAbsent(p, q -> sections(multiply(q)));
        for (final Set<Point> part : parts) {
          next.merge(part, e.getValue(), Z::add);
        }
      }
      weights = next;
    }
    Z total = Z.ZERO;
    for (final Map.Entry<Set<Point>, Z> e : weights.entrySet()) {
      total = total.add(e.getValue().multiply(e.getKey().size()));
    }
    return total;
  }
}
