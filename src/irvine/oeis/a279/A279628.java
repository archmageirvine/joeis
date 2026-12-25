package irvine.oeis.a279;

import irvine.math.cr.CR;
import irvine.oeis.gf.GroupedBeattyQuotient;

/**
 * A279628 Coefficients in the expansion of ([s] + [2s]x + [3s]x^2 + ...)/([r] + [2r]x + [3r]x^2 + ...); [ ] = floor, r = sqrt(2), s = sqrt(3).
 * @author Gregory Morse
 */
public class A279628 extends GroupedBeattyQuotient {

  /** Construct the sequence. */
  public A279628() {
    super(CR.THREE.sqrt(), CR.TWO.sqrt(), false);
  }
}
