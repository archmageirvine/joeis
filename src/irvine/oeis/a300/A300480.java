package irvine.oeis.a300;

import irvine.math.MemoryFunctionInt2;
import irvine.math.polynomial.ChebyshevPolynomials;
import irvine.math.polynomial.Polynomial;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.AntidiagonalSequence;

/**
 * A300480 Rectangular array read by antidiagonals: a(m,n) = 2 * Integral_{t&gt;=0} T_n((t+m)/2)*exp(-t)*dt, m&gt;=0, n&gt;=0, where T_n(x) is n-th Chebyshev polynomial of first kind.
 * @author Gregory Morse
 */
public class A300480 extends AntidiagonalSequence {
  /** Construct the sequence. */
  public A300480() {
    this(1);
  }

  /**
   * Choose the sign of the translation.
   * @param sign translation sign
   */
  protected A300480(final int sign) {
    super(0, new MemoryFunctionInt2<>() {
      private final ChebyshevPolynomials mPolynomials = new ChebyshevPolynomials(1);

      @Override
      protected Z compute(final int n, final int k) {
        final Polynomial<Z> source = mPolynomials.getValue(n);
        final Z step = Z.valueOf((long) sign * k);
        Q total = Q.ZERO;
        Z power = Z.ONE;
        Z moment = Z.ZERO;
        for (int j = 0; j <= n; ++j) {
          moment = moment.multiply(j).add(power);
          total = total.add(new Q(source.coeff(j).multiply(moment).multiply2(), Z.ONE.shiftLeft(j)));
          power = power.multiply(step);
        }
        return total.toZ();
      }
    });
  }
}
