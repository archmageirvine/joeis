package irvine.oeis.a327;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.HeinzComponents;
import irvine.oeis.LambdaSequence;

/**
 * A327076 Maximum divisor of n that is 1 or connected.
 * @author Gregory Morse
 */
public class A327076 extends LambdaSequence {

  /** Construct the sequence. */
  public A327076() {
    super(1, n -> {
      Z res = Z.ZERO;
      for (final Z d : Jaguar.factor(n).divisors()) {
        if (d.isOne() || HeinzComponents.connected(d)) {
          res = res.max(d);
        }
      }
      return res;
    });
  }
}
