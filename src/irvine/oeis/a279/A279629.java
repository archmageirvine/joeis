package irvine.oeis.a279;

import irvine.math.cr.CR;
import irvine.oeis.gf.GroupedBeattyQuotient;

/**
 * A279629 Coefficients in the expansion of ([s] + [2s]x + [3s]x^2 + ...)/([r] + [2r]x + [3r]x^2 + ...); [ ] = floor, r = sqrt(3), s = sqrt(2).
 * @author Gregory Morse
 */
public class A279629 extends GroupedBeattyQuotient {

  /** Construct the sequence. */
  public A279629() {
    super(CR.TWO.sqrt(), CR.THREE.sqrt(), false);
  }
}
