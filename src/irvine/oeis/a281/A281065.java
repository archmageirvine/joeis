package irvine.oeis.a281;

import irvine.math.cr.CR;
import irvine.math.polynomial.Polynomial;
import irvine.oeis.cons.PolynomialRootExpansionSequence;

/**
 * A281065 Decimal expansion of the greatest minimum separation between ten points in a unit square.
 * @author Gregory Morse
 */
public class A281065 extends PolynomialRootExpansionSequence {

  /** Construct the sequence. */
  public A281065() {
    super(0, Polynomial.create(
      819200, -14172160, 114038784, -563649536, 1899131648, -4564076288L, 7918461504L, -9722063488L,
      7803109440L, -2960321792L, -1038261808, 1526909568, 227573920, -1398966480, 1145811528,
      -462103584, 98015844, -11436428, 1180129), CR.valueOf(0.375), CR.valueOf(0.4375));
  }
}
