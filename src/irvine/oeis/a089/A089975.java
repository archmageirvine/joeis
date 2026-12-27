package irvine.oeis.a089;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaArray;

/**
 * A089975 Array read by ascending antidiagonals: T(n,k) is the number of n-letter words from a k-letter alphabet such that no letter appears more than twice.
 * @author Gregory Morse
 */
public class A089975 extends LambdaArray {

  /** Construct the sequence. */
  public A089975() {
    super(0, 0, 0, 1, (n, k) -> {
      final Z factorial = Functions.FACTORIAL.z(n);
      Z sum = Z.ZERO;
      for (int j = Math.max(0, n - k); j <= n / 2; ++j) {
        sum = sum.add(Binomial.binomial(k, j).multiply(Binomial.binomial(k - j, n - 2L * j)).multiply(factorial.shiftRight(j)));
      }
      return sum;
    });
  }
}
