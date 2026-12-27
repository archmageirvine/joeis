package irvine.oeis.a014;

import irvine.math.polynomial.Polynomial;
import irvine.math.z.Z;
import irvine.oeis.gf.PolynomialBellReversion;

/**
 * A014621 Triangle of numbers arising from analysis of Levine's sequence A011784.
 * @author Gregory Morse
 */
public class A014621 extends PolynomialBellReversion {

  /** Construct the sequence. */
  public A014621() {
    super(1);
  }

  @Override
  protected Polynomial<Z> weight(final int k, final Polynomial<Z> previous) {
    // Miyamoto's equation gives w(k) = y^(k-2) A_(k-1)(y).
    return previous.shift(k - 2);
  }
}
