package irvine.oeis.a118;

import irvine.math.cr.CR;
import irvine.math.polynomial.Polynomial;
import irvine.oeis.cons.PolynomialRootExpansionSequence;

/**
 * A118452 Decimal expansion of onset of logistic map 5-bifurcation.
 * @author Gregory Morse
 */
public class A118452 extends PolynomialRootExpansionSequence {

  /** Construct the sequence. */
  public A118452() {
    super(1, Polynomial.create(
      -28629151, -31399714, -14329471, 3613360, 13369804, 5836984, -1495060, -4002880, -1613676,
      1484268, 808298, -234632, -294146, 8008, 103556, -17344, -18092, 7488, 116, -700, 189, -22, 1), CR.valueOf(3.625), CR.valueOf(3.75));
  }
}
