package irvine.oeis.a392;

import irvine.math.function.Functions;
import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.CyclotomicPolynomials;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence2;

/**
 * A392387 Nullspace dimension of the periodic XX Heisenberg chain with n &gt; 1 sites.
 * @author Sean A. Irvine
 */
public class A392387 extends Sequence2 {

  private int mN = 1;

  // In the group of 2n-th roots write n = b*m, b a power of two, m odd.
  // By CRT, fold opposite roots in the 2b component by subtraction, keeping
  // b independent coordinates over Q(zeta_m). The cosine adds the reflected
  // coordinate. Each independent pair then uses two bits for b=1, four
  // bits otherwise (two with negative sign). Evaluate the weight at both
  // +1 and -1 to extract subsets of the prescribed cardinality parity.
  private Z weight(final int v, final int b, final boolean signed) {
    final Z w = b == 1 ? Binomial.binomial(2, v) : Binomial.binomial(4, v + 2);
    return signed && (v & 1) != 0 ? w.negate() : w;
  }

  private Z center(final int v, final int b, final int symmetry, final boolean signed) {
    // At a fixed point of reflection the same bit occurs twice.
    if (symmetry < 0) {
      return v == 0 && !signed ? Z.FOUR : Z.ZERO;
    }
    if ((v & 1) != 0) {
      return Z.ZERO;
    }
    final Z w = b == 1 ? Binomial.binomial(1, v / 2) : Binomial.binomial(2, 1 + v / 2);
    return signed && (v & 2) != 0 ? w.negate() : w;
  }

  // For distinct odd prime factors p,q, split the odd component into
  // m/(pq) independent p-by-q blocks. A block vanishes iff its entries
  // are row constants plus column constants (the relations from summing
  // all p-th or q-th roots of unity). Thus, after fixing the first column,
  // each other column is a translate of it. With just one prime all
  // columns must coincide. With no odd primes the single entry is zero.
  private Z block(final int b, final int q, final int symmetry, final boolean signed, final int[] col, final int pos) {
    final int p = col.length;
    final int lo = b == 1 ? 0 : -2;
    final int limit = symmetry == 0 ? p : (p + 1) / 2;
    if (pos < limit) {
      Z sum = Z.ZERO;
      for (int v = lo; v <= 2; ++v) {
        if ((q == 1 || symmetry < 0 && pos == 0) && v != 0) {
          continue;
        }
        col[pos] = v;
        if (symmetry != 0 && pos > 0) {
          col[p - pos] = symmetry * v;
        }
        sum = sum.add(block(b, q, symmetry, signed, col, pos + 1));
      }
      return sum;
    }
    Z first = symmetry == 0 ? weight(col[0], b, signed) : center(col[0], b, symmetry, signed);
    for (int i = 1; i < limit; ++i) {
      first = first.multiply(weight(col[i], b, signed));
    }
    if (first.isZero() || q == 1) {
      return first;
    }
    Z sum = Z.ZERO;
    final int range = p == 1 ? 0 : 2 - lo;
    for (int shift = -range; shift <= range; ++shift) {
      Z w = Z.ONE;
      for (final int v : col) {
        if (v + shift < lo || v + shift > 2) {
          w = Z.ZERO;
          break;
        }
        w = w.multiply(weight(v + shift, b, signed));
      }
      sum = sum.add(w);
    }
    return first.multiply(sum.pow(symmetry == 0 ? q - 1 : q / 2));
  }

  private Z count(final int b, final int p, final int q, final int parity, final boolean signed) {
    final int blocks = mN / b / p / q;
    final int[] col = new int[p];
    // Reflection sends r to b-r with sign minus, except at r=0.
    final int same = parity == 0 ? 1 : 0;
    final int opposite = b > 1 && (b / 2 & 1) == parity ? 1 : 0;
    final int pairs = ((b == 1 ? 1 : b / 2) * blocks - same - opposite) / 2;
    Z res = block(b, q, 0, signed, col, 0).pow(pairs);
    if (same != 0) {
      res = res.multiply(block(b, q, 1, signed, col, 0));
    }
    if (opposite != 0) {
      res = res.multiply(block(b, q, -1, signed, col, 0));
    }
    return res;
  }

  private Z exact(final PolynomialRing<Z> ring, final Polynomial<Z>[] terms, final int k, final Polynomial<Z> sum, final boolean odd) {
    if (k == terms.length) {
      return !odd && ring.isZero(sum) ? Z.ONE : Z.ZERO;
    }
    return exact(ring, terms, k + 1, sum, odd).add(exact(ring, terms, k + 1, ring.add(sum, terms[k]), !odd));
  }

  // General cyclotomic test for three or more distinct odd prime factors.
  @SuppressWarnings("unchecked")
  private Z exhaustive(final int parity) {
    final PolynomialRing<Z> ring = new PolynomialRing<>(Integers.SINGLETON);
    final Polynomial<Z> phi = CyclotomicPolynomials.cyclotomic(2L * mN);
    final Polynomial<Z>[] terms = new Polynomial[mN];
    for (int j = 0; j < mN; ++j) {
      final int t = 2 * j + parity;
      Polynomial<Z> a = ring.add(ring.monomial(Z.ONE, t), ring.monomial(Z.ONE, 2 * mN - t));
      while (a.degree() >= phi.degree()) {
        a = ring.subtract(a, ring.multiply(phi, a.leadingCoeff()).shift(a.degree() - phi.degree()));
      }
      terms[j] = a;
    }
    return exact(ring, terms, 0, ring.zero(), parity == 0);
  }

  @Override
  public Z next() {
    final int b = Integer.lowestOneBit(++mN);
    int m = mN / b;
    int p = 1;
    int q = 1;
    while (m > 1) {
      if (p != 1) {
        return exhaustive(0).add(exhaustive(1));
      }
      p = q;
      q = Functions.LPF.i(m);
      do {
        m /= q;
      } while (m % q == 0);
    }
    if (b == 1) {
      // Negating all roots interchanges the parity classes.
      return count(b, p, q, 0, false);
    }
    return count(b, p, q, 0, false).subtract(count(b, p, q, 0, true))
      .add(count(b, p, q, 1, false)).add(count(b, p, q, 1, true)).divide2();
  }
}
