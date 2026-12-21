package irvine.oeis.a327;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.HeinzComponents;
import irvine.oeis.LambdaSequence;

/**
 * A327390 Number of connected divisors of n.
 * @author Gregory Morse
 */
public class A327390 extends LambdaSequence {

  /** Construct the sequence. */
  public A327390() {
    super(1, n -> {
      Z res = Z.ZERO;
      for (final Z d : Jaguar.factor(n).divisors()) {
        if (d.isOne() || HeinzComponents.connected(d)) {
          res = res.add(1);
        }
      }
      return res;
    });
  }
}
