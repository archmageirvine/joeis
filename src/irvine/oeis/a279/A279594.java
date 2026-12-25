package irvine.oeis.a279;

import irvine.math.cr.CR;
import irvine.oeis.gf.GroupedBeattyQuotient;

/**
 * A279594 Coefficients in the expansion of 1/([r] + [2r]x + [3r]x^2 + ...); [ ] = floor, r = sqrt(6)/2.
 * @author Gregory Morse
 */
public class A279594 extends GroupedBeattyQuotient {

  /** Construct the sequence. */
  public A279594() {
    super(null, CR.SIX.sqrt().divide(2), false);
  }
}
