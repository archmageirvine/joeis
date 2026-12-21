package irvine.oeis.a322;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.HeinzComponents;
import irvine.oeis.LambdaSequence;

/**
 * A322306 Number of connected divisors of n. Number of connected submultisets of the n-th multiset multisystem (A302242).
 * @author Gregory Morse
 */
public class A322306 extends LambdaSequence {

  /** Construct the sequence. */
  public A322306() {
    super(1, n -> {
      Z res = Z.ZERO;
      for (final Z d : Jaguar.factor(n).divisors()) {
        if (HeinzComponents.connected(d)) {
          res = res.add(1);
        }
      }
      return res;
    });
  }
}
