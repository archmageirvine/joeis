package irvine.oeis.a279;

import irvine.math.cr.CR;
import irvine.oeis.gf.GroupedBeattyQuotient;

/**
 * A279586 Coefficients in the expansion of ([r^2] + [2r^2]x + [3r^2]x^2 + ...)/([r] + [2r]x + [3r]x^2 + ...); [ ] = floor, r = golden ratio = (1 + sqrt(5))/2.
 * @author Gregory Morse
 */
public class A279586 extends GroupedBeattyQuotient {

  /** Construct the sequence. */
  public A279586() {
    super(CR.FIVE.sqrt().add(3).divide(2), CR.FIVE.sqrt().add(1).divide(2), false);
  }
}
