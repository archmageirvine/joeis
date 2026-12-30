package irvine.oeis.a140;

import irvine.math.MemoryFunction1;
import irvine.math.function.Functions;
import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A140945 Triangle read by rows: counts series-parallel networks by the number of series connections.
 * @author Gregory Morse
 */
public class A140945 extends BaseTriangle {

  protected static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);

  // The compositional inverse u of log(1+xy)/y + log(1+x) - x
  // satisfies (1-y*u^2)u' = (1+y*u)(1+u). Store exponential coefficients.
  private final MemoryFunction1<Polynomial<Z>> mSquare = new MemoryFunction1<>() {
    @Override
    protected Polynomial<Z> compute(final int n) {
      Polynomial<Z> sum = RING.zero();
      for (int j = 1; j < n; ++j) {
        sum = RING.add(sum, RING.multiply(RING.multiply(mU.get(j), mU.get(n - j)), Binomial.binomial(n, j)));
      }
      return sum;
    }
  };

  private final MemoryFunction1<Polynomial<Z>> mU = new MemoryFunction1<>() {
    @Override
    protected Polynomial<Z> compute(final int n) {
      if (n <= 1) {
        return n == 1 ? RING.one() : RING.zero();
      }
      final Polynomial<Z> prev = get(n - 1);
      Polynomial<Z> sum = RING.add(prev, mSquare.get(n - 1));
      for (int j = 2; j < n; ++j) {
        sum = RING.add(sum, RING.multiply(RING.multiply(mSquare.get(j), get(n - j)), Binomial.binomial(n - 1, j)));
      }
      return RING.add(prev, sum.shift(1));
    }
  };

  protected A140945(final int start) {
    super(start, start, start);
  }

  /** Construct the sequence. */
  public A140945() {
    this(1);
  }

  // Substitution of log(1+x) removes the parallel classes.
  protected final MemoryFunction1<Polynomial<Z>> mSimple = new MemoryFunction1<>() {
    @Override
    protected Polynomial<Z> compute(final int n) {
      Polynomial<Z> sum = RING.monomial(Functions.STIRLING1.z(n, 1), 0);
      for (int j = 2; j <= n; ++j) {
        sum = RING.add(sum, RING.multiply(mU.get(j - 1), Functions.STIRLING1.z(n, j)));
      }
      return sum.shift(1);
    }
  };

  protected Polynomial<Z> component(final int n) {
    return n == 1 ? Polynomial.create(1, 1) : mU.get(n - 1).shift(1);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    return mU.get(n).coeff(k - 1);
  }
}
