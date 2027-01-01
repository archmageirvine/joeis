package irvine.oeis.a360;

import irvine.factor.factor.Jaguar;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a013.A013929;

/**
 * A360017 Nonsquarefree numbers k such that k - d is also a nonsquarefree number for all proper divisors d of k.
 * @author Gregory Morse
 */
public class A360017 extends FilterSequence {

  /** Construct the sequence. */
  public A360017() {
    super(1, new A013929(), n -> {
      for (final Z d : Jaguar.factor(n).divisors()) {
        if (!d.equals(n) && Predicates.SQUARE_FREE.is(n.subtract(d))) {
          return false;
        }
      }
      return true;
    });
  }
}
