package irvine.oeis.a366;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaArray;

/**
 * A366986 Square array T(n,k), n &gt;= 1, k &gt;= 0, read by antidiagonals downwards, where T(n,k) = Sum_{d|n} binomial(d+k-1,k).
 * @author Gregory Morse
 */
public class A366986 extends LambdaArray {

  /** Construct the sequence. */
  public A366986() {
    super(1, 0, 0, -1, (n, k) -> {
      Z sum = Z.ZERO;
      for (final Z d : Jaguar.factor(n + 1L).divisors()) {
        sum = sum.add(Binomial.binomial(d.add(k - 1), Z.valueOf(k)));
      }
      return sum;
    });
  }
}
