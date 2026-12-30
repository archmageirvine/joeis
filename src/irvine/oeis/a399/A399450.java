package irvine.oeis.a399;

import java.util.Arrays;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.CirculantDeterminant;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A399450 Array read by antidiagonals: T(n,k) = (1/n) * Sum_{x in (Z_n)^k} exp(2*Pi*i*det(circ(x))/n).
 * @author Gregory Morse
 */
public class A399450 extends UpperLeftTriangle {

  /** Construct the sequence. */
  public A399450() {
    super(1);
  }

  // At a ramified prime the cofactors in each cyclic diagonal are
  // equal, so every partial derivative is divisible by p. The last
  // base-p digit of every entry can therefore be omitted.
  private Z enumerate(final Z[] row, final int pos, final int q, final int p) {
    if (pos == row.length) {
      final long r = CirculantDeterminant.determinant(row).mod((long) q * p);
      return r == 0 ? Z.valueOf(p - 1) : r % q == 0 ? Z.NEG_ONE : Z.ZERO;
    }
    Z sum = Z.ZERO;
    for (int j = 0; j < q; ++j) {
      row[pos] = Z.valueOf(j);
      sum = sum.add(enumerate(row, pos + 1, q, p));
    }
    return sum;
  }

  private Z local(final int p, final int e, final int k) {
    int m = k;
    int v = 0;
    while (m % p == 0) {
      m /= p;
      ++v;
    }
    final Z prime = Z.valueOf(p);
    if (v > 0 && e > v + 1) {
      final int q = prime.pow(e - 1).intValueExact();
      // Ramanujan sum over the determinant residues, including the omitted lifts.
      return enumerate(new Z[k], 0, q, p).multiply(prime.pow(k)).divide(p - 1).divide(q).divide(p);
    }

    // Orbits of multiplication by p give the irreducible factors of
    // X^m - 1. In the unramified case sum out X - 1 first: the
    // remaining product of norms must vanish modulo p^e.
    final boolean[] seen = new boolean[m];
    seen[0] = v == 0;
    Z units = Z.ONE;
    final Z[] counts = new Z[e];
    Arrays.fill(counts, Z.ZERO);
    counts[0] = Z.ONE;
    for (int i = 0; i < m; ++i) {
      if (!seen[i]) {
        int d = 0;
        int j = i;
        do {
          seen[j] = true;
          j = (int) ((long) j * p % m);
          ++d;
        } while (j != i);
        final Z size = prime.pow(d);
        // A degree-d factor contributes d times its valuation.
        // If p divides k a singular residue contributes at least
        // v+1, once from each p-power cyclotomic factor.
        if (v != 0) {
          units = units.multiply(size.subtract(1));
          continue;
        }
        for (int t = e - 1; t >= 0; --t) {
          Z sum = Z.ZERO;
          for (int h = 0; h <= t / d; ++h) {
            sum = sum.add(counts[t - h * d].multiply(size.pow(e - 1 - h)));
          }
          counts[t] = sum.multiply(size.subtract(1));
        }
      }
    }
    Z nonzero = Z.ZERO;
    for (final Z count : counts) {
      nonzero = nonzero.add(count);
    }
    if (v == 0) {
      return prime.pow((long) e * (k - 1)).subtract(nonzero);
    }
    final Z singular = prime.pow(m).subtract(units);
    return e == 1
      ? singular.subtract(units.divide(p - 1)).multiply(prime.pow(k - m - 1))
      : singular.multiply(prime.pow((long) e * (k - 1) - m));
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    final FactorSequence fs = Jaguar.factor(n);
    Z result = Z.ONE;
    for (final Z p : fs.toZArray()) {
      result = result.multiply(local(p.intValueExact(), fs.getExponent(p), k));
    }
    return result;
  }
}
