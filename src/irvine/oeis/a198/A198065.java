package irvine.oeis.a198;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A198065 Triangle read by rows (n &gt;= 0, 0 &lt;= k &lt;= n, m = 5); T(n,k) = Sum{j=0..m} Sum{i=0..m} (-1)^(j+i)*C(i,j)*n^j*k^(m-j).
 * @author Gregory Morse
 */
public class A198065 extends LambdaTable {

  /** Construct the sequence. */
  public A198065() {
    super(0, 0, r -> new Integer[] {0, r}, (n, k) ->
      Z.THREE.multiply(n).multiply(Z.valueOf(k).pow(4)).subtract(Z.valueOf(k).pow(3).multiply(6)
        .multiply(Z.valueOf(n).square())).add(Z.valueOf(k).square().multiply(7).multiply(Z.valueOf(n)
        .pow(3))).subtract(Z.FOUR.multiply(k).multiply(Z.valueOf(n).pow(4))).add(Z.valueOf(n).pow(5)));
  }
}
