package irvine.oeis.a366;

import irvine.math.cr.CR;
import irvine.math.polynomial.Polynomial;
import irvine.oeis.cons.PolynomialRootExpansionSequence;

/**
 * A366163 Decimal expansion of the absolute value of the imaginary part of the smaller pair of the 4 complex roots of x^4 + x^2 + x + 1 = 0.
 * @author Gregory Morse
 */
public class A366163 extends PolynomialRootExpansionSequence {

  protected A366163(final int offset, final CR lo, final CR hi) {
    // Eliminate the real part from the real and imaginary equations of the quartic.
    super(offset, Polynomial.create(257, 0, -312, 0, -368, 0, -4480, 0, 7680, 0, -8192, 0, 4096), lo, hi);
  }

  /** Construct the sequence. */
  public A366163() {
    this(0, CR.valueOf(0.5), CR.valueOf(0.75));
  }
}
