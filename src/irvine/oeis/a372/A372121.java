package irvine.oeis.a372;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.EqualBlockSums;
import irvine.oeis.LambdaSequence;

/**
 * A372121 Row sums of A371783 and A371954 (k-quanimous partitions).
 * @author Gregory Morse
 */
public class A372121 extends LambdaSequence {

  /** Construct the sequence. */
  public A372121() {
    super(1, n -> {
      Z sum = Z.ZERO;
      for (final Z d : Jaguar.factor(n).divisors()) {
        sum = sum.add(EqualBlockSums.count(Math.toIntExact(n), d.intValueExact()));
      }
      return sum;
    });
  }
}
