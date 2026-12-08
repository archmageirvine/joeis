package irvine.oeis.a374;

import irvine.oeis.triangle.GeneratingFunctionTriangle;

/**
 * A374708 Triangle T read by rows: T(n,k) = (n - k)*n*(4*n^2 - 4*n*k + 2*k^2 - 1 + (-1)^k)/4, with 0 &lt;= k &lt; n.
 * n.
 * @author Gregory Morse
 */
public class A374708 extends GeneratingFunctionTriangle {

  /** Construct the sequence. */
  public A374708() {
    super(0,
      "1,11,2,11,-6,6,1,-18,-38,2,0,-2,-14,-2,1,0,0,-2,46,3,0,0,0,0,2,27,-4,0,"
        + "0,0,0,0,-7,-16,0,0,0,0,0,0,0,-4,0,0,0",
      "1,-5,-2,10,10,-1,-10,-20,5,4,5,20,-10,-20,-1,-1,-10,10,40,5,-2,0,2,-5,"
        + "-40,-10,10,1,0,0,1,20,10,-20,-5,0,0,0,0,-4,-5,20,10,0,0,0,0,0,0,1,-10,"
        + "-10,0,0,0,0,0,0,0,0,2,5,0,0,0,0,0,0,0,0,0,0,-1,0,0,0,0,0");
    setOffset(1);
  }
}
