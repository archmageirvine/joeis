package irvine.oeis.a354;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A354980 a(n) = Sum_{k=0..n} |Stirling1(k + n, n)|, row sums of A354979.
 * @author Gregory Morse
 */
public class A354980 extends LambdaSequence {

  /** Construct the sequence. */
  public A354980() {
    super(0, n -> A354980.entry(Math.toIntExact(n)));
  }

  private static Z entry(final int n) {
    Z sum = Z.ZERO;
    for (int k = 0; k <= n; ++k) {
      sum = sum.add(Functions.STIRLING1.z(n + k, n).abs());
    }
    return sum;
  }
}
