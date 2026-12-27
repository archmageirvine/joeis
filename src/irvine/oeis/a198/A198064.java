package irvine.oeis.a198;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A198064 Triangle read by rows (n &gt;= 0, 0 &lt;= k &lt;= n, m = 4); T(n,k) = Sum{j=0..m} Sum{i=0..m} (-1)^(j+i)*C(i,j)*n^j*k^(m-j).
 * @author Gregory Morse
 */
public class A198064 extends LambdaTable {

  /** Construct the sequence. */
  public A198064() {
    super(0, 0, r -> new Integer[] {0, r}, (n, k) ->
      Z.valueOf(k).pow(4).subtract(Z.valueOf(k).pow(3).multiply(2).multiply(n)).add(Z.valueOf(k).square()
        .multiply(4).multiply(Z.valueOf(n).square())).subtract(Z.THREE.multiply(k).multiply(Z.valueOf(n)
        .pow(3))).add(Z.valueOf(n).pow(4)));
  }
}
