package irvine.oeis.a279;

import irvine.math.cr.CR;
import irvine.oeis.gf.GroupedBeattyQuotient;

/**
 * A279593 Coefficients in the expansion of 1/([r] + [2r]x + [3r]x^2 + ...); [ ] = floor, r = sqrt(5)/2.
 * @author Gregory Morse
 */
public class A279593 extends GroupedBeattyQuotient {

  /** Construct the sequence. */
  public A279593() {
    super(null, CR.FIVE.sqrt().divide(2), false);
  }
}
