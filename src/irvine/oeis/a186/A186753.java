package irvine.oeis.a186;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaArray;

/**
 * A186753 T(n, k) = Sum_{i=0, n} (Sum_{j=0, k} C(i+j,i) * C(n-i+j,n-i) * C(i+k-j,k-j) * C(n-i+k-j,n-i)).
 * @author Gregory Morse
 */
public class A186753 extends LambdaArray {

  /** Construct the sequence. */
  public A186753() {
    super(0, (n, k) -> {
      Z sum = Z.ZERO;
      for (int i = 0; i <= n; ++i) {
        for (int j = 0; j <= k; ++j) {
          sum = sum.add(Functions.BINOMIAL.z(i + j, i).multiply(Functions.BINOMIAL.z(n - i + j, j))
            .multiply(Functions.BINOMIAL.z(i + k - j, i)).multiply(Functions.BINOMIAL.z(n - i + k - j, n - i)));
        }
      }
      return sum;
    });
  }
}
