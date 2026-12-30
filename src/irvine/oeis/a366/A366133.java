package irvine.oeis.a366;

import irvine.oeis.a005.A005444;
import irvine.oeis.triangle.BinomialScaledTriangle;

/**
 * A366133 Triangle read by rows: coefficients in expansion of another Asveld's polynomials Pi_j(x).
 * @author Gregory Morse
 */
public class A366133 extends BinomialScaledTriangle {

  /** Construct the sequence. */
  public A366133() {
    super(new A005444(), false);
  }
}
