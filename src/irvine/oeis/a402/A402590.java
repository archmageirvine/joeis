package irvine.oeis.a402;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A402590 a(n) = 1 if no subset of its nontrivial divisors {1 &lt; d &lt; n : d | n} can sum to n, otherwise 0.
 * @author Gregory Morse
 */
public class A402590 extends LambdaSequence {

  /** Construct the sequence. */
  public A402590() {
    super(1, n -> {
      Z sums = Z.ONE;
      for (final Z d : Jaguar.factor(n).divisors()) {
        if (!d.isOne() && d.compareTo(Z.valueOf(n)) < 0) {
          sums = sums.or(sums.shiftLeft(d.intValueExact()));
          if (sums.testBit(n.intValue())) {
            return Z.ZERO;
          }
        }
      }
      return Z.ONE;
    });
  }
}
