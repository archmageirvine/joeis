package irvine.oeis.a279;

import irvine.math.cr.CR;
import irvine.oeis.gf.GroupedBeattyQuotient;

/**
 * A279588 Coefficients in the expansion of 1/([r] + [2r]x + [3r]x^2 + ...); [ ] = floor, r = sqrt(3).
 * @author Gregory Morse
 */
public class A279588 extends GroupedBeattyQuotient {

  /** Construct the sequence. */
  public A279588() {
    super(null, CR.THREE.sqrt(), false);
  }
}
