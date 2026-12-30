package irvine.oeis.a402;

import irvine.math.cr.CR;
import irvine.math.cr.StieltjesGamma;
import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A402014 Decimal expansion of L'(1,chi_5)/L(1,chi_5), where chi_5 is the Dirichlet character kronecker(5,.).
 * @author Gregory Morse
 */
public class A402014 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A402014() {
    this(0, 5);
  }

  /**
   * Construct the absolute logarithmic derivative at 1.
   * @param offset decimal offset
   * @param d fundamental discriminant of a nonprincipal quadratic character
   */
  protected A402014(final int offset, final int d) {
    super(offset, value(d).abs());
  }

  private static CR value(final int d) {
    // L(s) = q^(-s) sum_a chi(a) zeta(s,a/q). The poles at 1 cancel.
    final int q = Math.abs(d);
    CR constant = CR.ZERO;
    CR linear = CR.ZERO;
    for (int a = 1; a < q; ++a) {
      final int chi = Functions.KRONECKER.i(d, a);
      if (chi != 0) {
        final Q x = new Q(a, q);
        constant = constant.add(new StieltjesGamma(0, x).multiply(chi));
        linear = linear.subtract(new StieltjesGamma(1, x).multiply(chi));
      }
    }
    return linear.divide(constant).subtract(CR.valueOf(q).log());
  }
}
