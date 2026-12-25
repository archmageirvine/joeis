package irvine.oeis.a279;

import irvine.math.cr.CR;
import irvine.oeis.gf.GroupedBeattyQuotient;

/**
 * A279590 Coefficients in the expansion of 1/([r] + [2r]x + [3r]x^2 + ...); [ ] = floor, r = e - 1.
 * @author Gregory Morse
 */
public class A279590 extends GroupedBeattyQuotient {

  /** Construct the sequence. */
  public A279590() {
    super(null, CR.E.subtract(1), false);
  }
}
