package irvine.oeis.a014;

import irvine.math.polynomial.Polynomial;
import irvine.math.z.Z;
import irvine.oeis.gf.PolynomialBellReversion;

/**
 * A014622 Row sums of A014621.
 * @author Gregory Morse
 */
public class A014622 extends PolynomialBellReversion {

  /** Construct the sequence. */
  public A014622() {
    super(1);
  }

  @Override
  protected Polynomial<Z> weight(final int k, final Polynomial<Z> previous) {
    // Evaluate the row polynomials of A014621 at 1, so the shift disappears.
    return previous;
  }
}
