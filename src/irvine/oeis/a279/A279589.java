package irvine.oeis.a279;

import irvine.math.cr.CR;
import irvine.oeis.gf.GroupedBeattyQuotient;

/**
 * A279589 Coefficients in the expansion of 1/([r] + [2r]x + [3r]x^2 + ...); [ ] = floor, r = -1 + sqrt(5).
 * @author Gregory Morse
 */
public class A279589 extends GroupedBeattyQuotient {

  /** Construct the sequence. */
  public A279589() {
    super(null, CR.FIVE.sqrt().subtract(1), false);
  }
}
