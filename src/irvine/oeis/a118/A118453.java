package irvine.oeis.a118;

import irvine.math.cr.CR;
import irvine.math.polynomial.Polynomial;
import irvine.oeis.cons.PolynomialRootExpansionSequence;

/**
 * A118453 Decimal expansion of onset of logistic map 6-bifurcation.
 * @author Gregory Morse
 */
public class A118453 extends PolynomialRootExpansionSequence {

  /** Construct the sequence. */
  public A118453() {
    super(1, Polynomial.create(
      3063651608241L, 583552687284L, 1847916843066L, -195203691396L, -266965430067L, -930539982708L,
      -32353949026L, -20846657216L, 268499651644L, 203273817100L, -70347416426L, -23477492116L,
      -148805533357L, 63425976316L, 29299283358L, 1219753488, 10442067223L, -25709485160L,
      5757007476L, 945192256, 3195434424L, 746246488, -3839476860L, 1483852216, 347099271,
      -126361652, -100717898, -75365092, 137026587, -48885412, -12966642, 16770304, -5563348, 195228,
      516582, -225060, 52181, -7676, 722, -40, 1), CR.valueOf(3.625), CR.valueOf(3.75));
  }
}
