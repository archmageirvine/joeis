package irvine.oeis.a187;

import irvine.oeis.a135.A135080;
import irvine.oeis.triangle.TruncatedIterationTriangle;

/**
 * A187005 Triangle, read by rows, where row n equals the coefficients of y^k in R_{n-1}(y+y^2) for k=1..n where R_n(y) is the n-th row polynomial in y for n&gt;1 with R_1(y)=y.
 * R_n(y) is the n-th row polynomial in y for n&gt;1 with R_1(y)=y.
 * @author Gregory Morse
 */
public class A187005 extends TruncatedIterationTriangle {

  /** Construct the sequence. */
  public A187005() {
    super(1, new A135080());
  }
}
