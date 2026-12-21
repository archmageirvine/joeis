package irvine.oeis.a386;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A386634 Number of inseparable type set partitions of {1..n}.
 * @author Gregory Morse
 */
public class A386634 extends LambdaSequence {

  /** Construct the sequence. */
  public A386634() {
    super(0, n -> {
      Z sum = Z.ZERO;
      for (long j = 0; j < n / 2; ++j) {
        sum = sum.add(Binomial.binomial(n, j).multiply(Functions.BELL.z(j)));
      }
      return sum;
    });
  }
}
