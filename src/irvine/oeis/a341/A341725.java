package irvine.oeis.a341;

import irvine.oeis.a005.A005923;
import irvine.oeis.triangle.BinomialScaledTriangle;

/**
 * A341725 Triangle read by rows: coefficients in expansion of Asveld's polynomials p_j(x).
 * @author Gregory Morse
 */
public class A341725 extends BinomialScaledTriangle {

  /** Construct the sequence. */
  public A341725() {
    super(new A005923(), false);
  }
}
