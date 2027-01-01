package irvine.oeis.a193;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A193279 Number of distinct sums of distinct proper divisors of n.
 * @author Gregory Morse
 */
public class A193279 extends LambdaSequence {

  /** Construct the sequence. */
  public A193279() {
    super(1, n -> {
      Z sums = Z.ONE;
      for (final Z d : Jaguar.factor(n).divisors()) {
        if (d.longValue() != n) {
          sums = sums.or(sums.shiftLeft(d.intValueExact()));
        }
      }
      return Z.valueOf(sums.bitCount() - 1);
    });
  }
}
