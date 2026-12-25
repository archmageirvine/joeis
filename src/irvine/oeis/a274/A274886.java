package irvine.oeis.a274;

import irvine.oeis.CatalanQPolynomials;
import irvine.oeis.triangle.FinitePolynomialRows;

/**
 * A274886 Triangle read by rows, the q-analog of the extended Catalan numbers A057977.
 * @author Gregory Morse
 */
public class A274886 extends FinitePolynomialRows {

  /** Construct the sequence. */
  public A274886() {
    super(0, 0, CatalanQPolynomials::extended);
  }
}
