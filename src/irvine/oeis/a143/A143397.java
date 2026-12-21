package irvine.oeis.a143;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A143397 Triangle T(n,k)=number of forests of labeled rooted trees of height at most 1, with n labels and k nodes, where any root may contain &gt;= 1 labels, n &gt;= 0, 0&lt;=k&lt;=n.
 * @author Gregory Morse
 */
public class A143397 extends LambdaTriangle {

  /** Construct the sequence. */
  public A143397() {
    super(0, (n, k) -> {
      Z sum = Z.ZERO;
      for (int j = 0; j <= k; ++j) {
        sum = sum.add(Binomial.binomial(n, j).multiply(Functions.STIRLING2.z(n - j, k - j)).multiply(Z.valueOf(k - j).pow(j)));
      }
      return sum;
    });
  }
}
