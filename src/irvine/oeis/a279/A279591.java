package irvine.oeis.a279;

import irvine.math.cr.CR;
import irvine.oeis.gf.GroupedBeattyQuotient;

/**
 * A279591 Coefficients in the expansion of 1/([r] + [2r]x + [3r]x^2 + ...); [ ] = floor, r = e/2.
 * @author Gregory Morse
 */
public class A279591 extends GroupedBeattyQuotient {

  /** Construct the sequence. */
  public A279591() {
    super(null, CR.E.divide(2), false);
  }
}
