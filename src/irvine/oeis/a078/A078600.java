package irvine.oeis.a078;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.group.GaloisField;
import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.IrreduciblePolynomials;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence2;
import irvine.oeis.a246.A246655;

/**
 * A078600 Number of permutation polynomials over F_q of degree &lt; q-2, as q runs through the prime powers &gt;= 2.
 * @author Sean A. Irvine
 * @author Gregory Morse
 */
public class A078600 extends Sequence2 {

  private final Sequence mPrimePowers = new A246655();

  private static int encode(final Polynomial<Z> polynomial, final int p) {
    int number = 0;
    for (int d = polynomial.degree(); d >= 0; --d) {
      number = p * number + polynomial.coeff(d).intValue();
    }
    return number;
  }

  private static final class Census {
    private final int[][] mAdd;
    private final int[][] mMultiply;
    private final Map<Z, Z[]> mCounts = new HashMap<>();
    private final int mQ;

    private static Polynomial<Z> modulus(final GaloisField base, final PolynomialRing<Z> ring,
                                        final List<Polynomial<Z>> elements, final int prime, final int degree) {
      if (degree == 1) {
        return ring.x();
      }
      final Polynomial<Z> leading = ring.monomial(Z.ONE, degree);
      for (int k = 1; k < elements.size(); ++k) {
        if (k % prime != 0) {
          final Polynomial<Z> candidate = ring.add(leading, elements.get(k));
          if (IrreduciblePolynomials.isIrreducible(base, candidate)) {
            return candidate;
          }
        }
      }
      throw new IllegalStateException("No irreducible polynomial of degree " + degree);
    }

    // Reduce a product by the monic defining polynomial.
    private static Polynomial<Z> reduce(final PolynomialRing<Z> ring, Polynomial<Z> p, final Polynomial<Z> modulus) {
      while (p.degree() >= modulus.degree()) {
        p = ring.subtract(p, ring.multiply(modulus, p.coeff(p.degree())).shift(p.degree() - modulus.degree()));
      }
      return p;
    }

    private Census(final int prime, final int degree, final int size) {
      mQ = size;
      final GaloisField base = new GaloisField(prime);
      final PolynomialRing<Z> ring = new PolynomialRing<>(base);
      final List<Polynomial<Z>> elements = new ArrayList<>();
      for (int n = 0; n < size; ++n) {
        final List<Z> coeffs = new ArrayList<>();
        for (int t = n; t > 0; t /= prime) {
          coeffs.add(Z.valueOf(t % prime));
        }
        elements.add(ring.create(coeffs));
      }
      final Polynomial<Z> modulus = modulus(base, ring, elements, prime, degree);
      mAdd = new int[size][size];
      mMultiply = new int[size][size];
      for (int x = 0; x < size; ++x) {
        for (int y = 0; y < size; ++y) {
          mAdd[x][y] = encode(ring.add(elements.get(x), elements.get(y)), prime);
          mMultiply[x][y] = encode(reduce(ring, ring.multiply(elements.get(x), elements.get(y)), modulus), prime);
        }
      }
    }

    private Z permutations(final int x, final Z used, final int sum) {
      if (x == mQ) {
        return sum == 0 ? Z.ONE : Z.ZERO;
      }
      final Z[] counts = mCounts.computeIfAbsent(used, k -> new Z[mQ]);
      if (counts[sum] == null) {
        Z count = Z.ZERO;
        for (int y = 2; y < mQ; ++y) {
          if (!used.testBit(y)) {
            count = count.add(permutations(x + 1, used.setBit(y), mAdd[sum][mMultiply[x][y]]));
          }
        }
        counts[sum] = count;
      }
      return counts[sum];
    }
  }

  @Override
  public Z next() {
    final Z q = mPrimePowers.next();
    if (Z.TWO.equals(q)) {
      return Z.ZERO;
    }
    final FactorSequence fs = Jaguar.factor(q);
    final Z p = fs.toZArray()[0];
    final Census census = new Census(p.intValueExact(), fs.getExponent(p), q.intValueExact());
    // Interpolation gives the two leading coefficients as -sum f(x)
    // and -sum x*f(x). The first vanishes for permutations when q > 2.
    // Output affine transformations preserve the second condition and
    // give a unique representative with f(0)=0 and f(1)=1.
    return census.permutations(2, Z.THREE, 1).multiply(q).multiply(q.subtract(1));
  }
}
