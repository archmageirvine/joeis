package irvine.oeis.a187;

import irvine.oeis.a135.A135080;
import irvine.oeis.triangle.TruncatedIterationTriangle;

/**
 * A187115 Triangle, read by rows, where row n equals the coefficients of y^k in R_{n-1}(y+y^2) for k=2..n, where R_n(y) is the n-th row polynomial in y for n&gt;=2 with R_2(y)=y^2.
 * R_n(y) is the n-th row polynomial in y for n&gt;=2 with R_2(y)=y^2.
 * @author Gregory Morse
 */
public class A187115 extends TruncatedIterationTriangle {

  /** Construct the sequence. */
  public A187115() {
    super(2, new A135080(), 1);
  }
}
