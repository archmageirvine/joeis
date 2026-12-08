package irvine.oeis.a187;

import irvine.oeis.a135.A135080;
import irvine.oeis.triangle.TruncatedIterationTriangle;

/**
 * A187120 Triangle, read by rows, where row n equals the coefficients of y^k in R_{n-1}(y+y^2) for k=3..n, where R_n(y) is the n-th row polynomial in y for n&gt;=3 with R_3(y)=y^3.
 * R_n(y) is the n-th row polynomial in y for n&gt;=3 with R_3(y)=y^3.
 * @author Gregory Morse
 */
public class A187120 extends TruncatedIterationTriangle {

  /** Construct the sequence. */
  public A187120() {
    super(3, new A135080(), 2);
  }
}
