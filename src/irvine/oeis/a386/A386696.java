package irvine.oeis.a386;

import irvine.math.cr.CR;
import irvine.math.polynomial.Polynomial;
import irvine.oeis.cons.PolynomialRootExpansionSequence;

/**
 * A386696 Decimal expansion of the volume of a snub square antiprism with unit edges.
 * @author Gregory Morse
 */
public class A386696 extends PolynomialRootExpansionSequence {

  /** Construct the sequence. */
  public A386696() {
    super(1, Polynomial.create(-892448, 0, 4759488, 0, 11588832, 0, -48347280, 0, -85726026, 0, 0, 0, 531441), CR.valueOf(3.5), CR.valueOf(3.625));
  }
}
