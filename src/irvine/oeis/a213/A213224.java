package irvine.oeis.a213;

import java.util.Map;
import java.util.TreeMap;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.MemoryFunction1;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A213224 Minimal order A(n,k) of degree-n irreducible polynomials over GF(prime(k)); square array A(n,k), n&gt;=1, k&gt;=1, read by antidiagonals.
 * @author Gregory Morse
 */
public class A213224 extends UpperLeftTriangle {
  private final MemoryFunction1<MemoryFunction1<Z>> mCyclotomic = new MemoryFunction1<>() {
    @Override
    protected MemoryFunction1<Z> compute(final int column) {
      final Z field = Functions.PRIME.z(column);
      return new MemoryFunction1<>() {
        @Override
        protected Z compute(final int n) {
          Z block = field.pow(n).subtract(1);
          for (int d = 1; d < n; ++d) {
            if (n % d == 0) {
              block = block.divide(get(d));
            }
          }
          return block;
        }
      };
    }
  };

  /** Construct the sequence. */
  public A213224() {
    super(1);
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    if (n == 1) {
      return Z.ONE;
    }
    final Z field = Functions.PRIME.z(k);
    final Z[] degreeFactors = Jaguar.factor(n).toZArray();
    final Z[] cofactorPowers = new Z[degreeFactors.length];
    Z common = field.pow(n).subtract(1);
    for (int i = 0; i < cofactorPowers.length; ++i) {
      cofactorPowers[i] = field.pow(n / degreeFactors[i].intValueExact()).subtract(1);
      common = common.gcd(cofactorPowers[i]);
    }
    final Map<Z, Integer> factors = new TreeMap<>();
    // Only primes occurring above the common valuation can distinguish any proper subfield.
    final Z value = field.pow(n).subtract(1);
    Z remainder = value.divide(common);
    for (int d = 1; d <= n; ++d) {
      if (n % d == 0) {
        final Z block = remainder.gcd(mCyclotomic.get(k).get(d));
        remainder = remainder.divide(block);
        final FactorSequence fs = Jaguar.factor(block);
        for (final Z p : fs.toZArray()) {
          factors.put(p, Functions.VALUATION.i(value, p));
        }
      }
    }
    Z[] best = new Z[1 << cofactorPowers.length];
    best[0] = Z.ONE;
    for (final Map.Entry<Z, Integer> factor : factors.entrySet()) {
      final Z[] next = best.clone();
      final Z p = factor.getKey();
      Z power = Z.ONE;
      int covered = 0;
      for (int e = 1; e <= factor.getValue(); ++e) {
        power = power.multiply(p);
        int mask = covered;
        for (int i = 0; i < cofactorPowers.length; ++i) {
          if (!cofactorPowers[i].mod(power).isZero()) {
            mask |= 1 << i;
          }
        }
        if (mask != covered) {
          covered = mask;
          // This is the least power of p with this set of excluded subfields.
          for (int j = 0; j < best.length; ++j) {
            if (best[j] != null) {
              final Z candidate = best[j].multiply(power);
              final int dest = j | mask;
              if (next[dest] == null || candidate.compareTo(next[dest]) < 0) {
                next[dest] = candidate;
              }
            }
          }
        }
      }
      best = next;
    }
    return best[best.length - 1];
  }
}
