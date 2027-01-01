package irvine.oeis.a378;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A378447 Difference between {the number of distinct sums of distinct divisors of n} and {the number of distinct sums of distinct proper divisors of n}.
 * @author Gregory Morse
 */
public class A378447 extends LambdaSequence {

  /** Construct the sequence. */
  public A378447() {
    super(1, n -> {
      Z sums = Z.ONE;
      for (final Z d : Jaguar.factor(n).divisors()) {
        if (d.longValueExact() < n) {
          sums = sums.or(sums.shiftLeft(d.intValueExact()));
        }
      }
      return Z.valueOf(sums.or(sums.shiftLeft(Math.toIntExact(n))).bitCount() - sums.bitCount());
    });
  }
}
