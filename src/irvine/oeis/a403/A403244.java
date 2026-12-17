package irvine.oeis.a403;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.MemoryFunction1;
import irvine.math.function.Functions;
import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.a059.A059441;

/**
 * A403244 Number of acyclic orientations of the complete multipartite graph K_{e_1, e_2, ..., e_k}, where n = Product_{i=1..k} p_i^{e_i} is the prime factorization of n.
 * @author Sean A. Irvine
 */
public class A403244 extends A059441 {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private long mN = 0;
  private final MemoryFunction1<Polynomial<Z>> mB = new MemoryFunction1<>() {
    @Override
    protected Polynomial<Z> compute(final int n) {
      final Z[] vec = new Z[n + 1];
      vec[0] = Z.ZERO;
      for (int m = 1; m <= n; ++m) {
        vec[m] = Functions.STIRLING2.z(n, m);
      }
      return Polynomial.create(vec);
    }
  };

  private Z coeff(final long j, final FactorSequence fs) {
    Polynomial<Z> prod = RING.one();
    for (final Z p : fs.toZArray()) {
      final int e = fs.getExponent(p);
      prod = RING.multiply(prod, mB.get(e), (int) j);
    }
    return prod.coeff(j);
  }

  @Override
  public Z next() {
    ++mN;
    final FactorSequence fs = Jaguar.factor(mN);
    return Integers.SINGLETON.sum(fs.omega(), fs.bigOmega(),
      j -> Z.NEG_ONE.pow(j).multiply(Functions.FACTORIAL.z(j)).multiply(coeff(j, fs))
    ).abs();
  }
}
