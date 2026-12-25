package irvine.oeis.a279;

import irvine.math.cr.CR;
import irvine.oeis.gf.GroupedBeattyQuotient;

/**
 * A279595 Coefficients in the expansion of 1/([r] + [2r]x + [3r]x^2 + ...); [ ] = floor, r = sqrt(e).
 * @author Gregory Morse
 */
public class A279595 extends GroupedBeattyQuotient {

  /** Construct the sequence. */
  public A279595() {
    super(null, CR.E.sqrt(), false);
  }
}
