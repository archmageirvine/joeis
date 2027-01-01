package irvine.oeis.a281;

import irvine.math.cr.CR;
import irvine.math.polynomial.Polynomial;
import irvine.oeis.cons.PolynomialRootExpansionSequence;

/**
 * A281115 Decimal expansion of the greatest minimal separation between ten points in a unit circle.
 * @author Gregory Morse
 */
public class A281115 extends PolynomialRootExpansionSequence {

  /** Construct the sequence. */
  public A281115() {
    super(0, Polynomial.create(
      27556, 0, -176440, 0, 481476, 0, -754052, 0, 763206, 0, -529874, 0, 260179, 0, -91428, 0,
      22899, 0, -3998, 0, 463, 0, -32, 0, 1), CR.valueOf(0.625), CR.valueOf(0.75));
  }
}
