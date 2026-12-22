package irvine.oeis.a289;

import irvine.math.MemoryFunction1;
import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.recur.GeneratingFunctionSequence;
import irvine.oeis.triangle.LambdaArray;

/**
 * A289481 Number A(n,k) of Dyck paths of semilength k*n and height n; square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals.
 * @author Gregory Morse
 */
public class A289481 extends LambdaArray {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private final MemoryFunction1<GeneratingFunctionSequence> mHeights;

  private static Polynomial<Z> denominator(final int h) {
    final Z[] d = new Z[h / 2 + 1];
    for (int j = 0; j < d.length; ++j) {
      final Z c = Binomial.binomial(h - j, j);
      d[j] = (j & 1) == 0 ? c : c.negate();
    }
    return Polynomial.create(d);
  }

  private A289481(final MemoryFunction1<GeneratingFunctionSequence> heights) {
    super(0, (n, k) -> heights.get(n).a((long) n * k));
    mHeights = heights;
  }

  /** Construct the sequence. */
  public A289481() {
    this(new MemoryFunction1<GeneratingFunctionSequence>() {
      @Override
      protected GeneratingFunctionSequence compute(final int h) {
        // With D(0)=D(1)=1 and D(h+1)=D(h)-x*D(h-1),
        // subtract the two bounded-height series to obtain x^h/(D(h)*D(h+1)).
        return new GeneratingFunctionSequence(RING.monomial(Z.ONE, h),
          RING.multiply(denominator(h), denominator(h + 1)));
      }
    });
  }

  @Override
  public Z a(final long n, final long k) {
    return n < 0 || k < 0 ? Z.ZERO : mHeights.get(Math.toIntExact(n)).a(Math.multiplyExact(k, n));
  }
}
