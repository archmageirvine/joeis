package irvine.oeis.a279;

import irvine.math.cr.CR;
import irvine.oeis.gf.GroupedBeattyQuotient;

/**
 * A279592 Coefficients in the expansion of 1/([r] + [2r]x + [3r]x^2 + ...); [ ] = floor, r = Pi/2.
 * @author Gregory Morse
 */
public class A279592 extends GroupedBeattyQuotient {

  /** Construct the sequence. */
  public A279592() {
    super(null, CR.PI.divide(2), false);
  }
}
