package irvine.oeis.a333;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A333808 Sum of distinct prime divisors of n that are &lt; sqrt(n).
 * @author Gregory Morse
 */
public class A333808 extends LambdaSequence {

  /** Construct the sequence. */
  public A333808() {
    super(1, n -> {
      Z sum = Z.ZERO;
      for (final Z p : Jaguar.factor(n).toZArray()) {
        if (p.square().compareTo(Z.valueOf(n)) < 0) {
          sum = sum.add(p);
        }
      }
      return sum;
    });
  }
}
