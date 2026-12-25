package irvine.oeis.a279;

import irvine.math.cr.CR;
import irvine.oeis.gf.GroupedBeattyQuotient;

/**
 * A279587 Coefficients in the expansion of 1/([r] + [2r]x + [3r]x^2 + ...); [ ] = floor, r = sqrt(2).
 * @author Gregory Morse
 */
public class A279587 extends GroupedBeattyQuotient {

  /** Construct the sequence. */
  public A279587() {
    super(null, CR.TWO.sqrt(), false);
  }
}
