package irvine.oeis.a175;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A175685 Array a(n,m) = Sum_{j=floor((n-1)/2)-m..floor(n-1)/2} binomial(n-j-1,j) read by antidiagonals.
 * @author Gregory Morse
 */
public class A175685 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A175685() {
    super(1, 1, 0, 1, (n, m) -> {
      final int end = (n - 1) / 2;
      Z sum = Z.ZERO;
      for (int j = Math.max(0, end - m); j <= end; ++j) {
        sum = sum.add(Functions.BINOMIAL.z(n - j - 1, j));
      }
      return sum;
    });
  }
}
