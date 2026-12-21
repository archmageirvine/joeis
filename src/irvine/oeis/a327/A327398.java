package irvine.oeis.a327;

import irvine.factor.factor.Jaguar;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.HeinzComponents;
import irvine.oeis.LambdaSequence;

/**
 * A327398 Maximum connected squarefree divisor of n.
 * @author Gregory Morse
 */
public class A327398 extends LambdaSequence {

  /** Construct the sequence. */
  public A327398() {
    super(1, n -> {
      Z res = Z.ZERO;
      for (final Z d : Jaguar.factor(n).divisors()) {
        if (d.isOne() || (Predicates.SQUARE_FREE.is(d) && HeinzComponents.connected(d))) {
          res = res.max(d);
        }
      }
      return res;
    });
  }
}
