package irvine.oeis.a372;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A372349 a(n) = Sum_{j=0..n} p(n - j, j) where p(n, x) = Sum_{k=0..n} k! * abs(Stirling1(n, k)) * x^k.
 * @author Gregory Morse
 */
public class A372349 extends LambdaSequence {

  /** Construct the sequence. */
  public A372349() {
    super(0, n -> A372349.entry(Math.toIntExact(n)));
  }

  private static Z entry(final int n) {
    Z sum = Z.ZERO;
    for (int j = 0; j <= n; ++j) {
      Z power = Z.ONE;
      for (int k = 0; k <= n - j; ++k) {
        sum = sum.add(power.multiply(Functions.FACTORIAL.z(k)).multiply(Functions.STIRLING1.z(n - j, k).abs()));
        power = power.multiply(j);
      }
    }
    return sum;
  }
}
