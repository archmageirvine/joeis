package irvine.oeis.a398;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.oeis.cons.DecimalExpansionSequence;
import irvine.oeis.cons.PrimeLogSum;

/**
 * A398008 Decimal expansion of Sum_{k&gt;=1} d(k) * log(k) / k^2, where d(k) is the number of divisors of k (A000005).
 * @author Gregory Morse
 */
public class A398008 extends DecimalExpansionSequence {

  // Absolute derivative of zeta(s)^a * zeta(2s)^b at s = 2.
  private static CR derivative(final int a, final int b) {
    final CR z2 = Zeta.zeta(2);
    final CR z4 = Zeta.zeta(4);
    final CR t = new PrimeLogSum(2, false).multiply(a);
    final CR u = b == 0 ? CR.ZERO : new PrimeLogSum(4, false).multiply(2L * b);
    return z2.pow(a).multiply(z4.pow(b)).multiply(t.add(u)).abs();
  }

  protected A398008(final int offset, final int a, final int b) {
    super(offset, derivative(a, b));
  }

  /** Construct the sequence. */
  public A398008() {
    this(1, 2, 0);
  }
}
