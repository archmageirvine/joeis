package irvine.oeis.a198;

import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A198063 Triangle read by rows (n &gt;= 0, 0 &lt;= k &lt;= n, m = 3); T(n,k) = Sum{j=0..m} Sum{i=0..m} (-1)^(j+i)*C(i,j)*n^j*k^(m-j).
 * @author Gregory Morse
 */
public class A198063 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A198063() {
    super(0, 0, 0, (n, k) ->
      Z.valueOf(k).square().multiply(2).multiply(n).subtract(Z.TWO.multiply(k).multiply(Z.valueOf(n)
        .square())).add(Z.valueOf(n).pow(3)));
  }
}
