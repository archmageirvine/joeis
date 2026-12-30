package irvine.oeis.a277;

import irvine.math.cr.CR;
import irvine.math.cr.LambertW;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A277522 Decimal expansion of the first derivative of the infinite power tower function x^x^x... at x = 1/2.
 * @author Gregory Morse
 */
public class A277522 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A277522() {
    this(0, 1);
  }

  /**
   * Absolute derivative of the infinite power tower at one half.
   * @param offset first index
   * @param order derivative order
   */
  protected A277522(final int offset, final int order) {
    super(offset, derivative(order).abs());
  }

  private static CR derivative(final int n) {
    // Taylor coefficients at x = 1/2: t = exp(u), u = t log(x).
    final CR[] t = new CR[n + 1];
    final CR[] u = new CR[n + 1];
    u[0] = LambertW.principal(CR.LOG2).negate();
    t[0] = u[0].exp();
    for (int k = 1; k <= n; ++k) {
      CR s = CR.ZERO;
      CR h = CR.ZERO;
      for (int j = 1; j <= k; ++j) {
        s = s.add(t[k - j].multiply(Z.ONE.shiftLeft(j)).divide((j & 1) == 1 ? j : -j));
        if (j < k) {
          h = h.add(u[j].multiply(j).multiply(t[k - j]));
        }
      }
      t[k] = t[0].multiply(s).add(h.divide(k)).divide(CR.ONE.subtract(u[0]));
      u[k] = s.subtract(t[k].multiply(CR.LOG2));
    }
    return t[n].multiply(Functions.FACTORIAL.z(n));
  }
}
