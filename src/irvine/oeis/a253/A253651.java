package irvine.oeis.a253;

import irvine.factor.factor.Jaguar;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000217;

/**
 * A253651 Triangular numbers that are the product of a triangular number and a prime number.
 * @author Gregory Morse
 */
public class A253651 extends FilterSequence {

  /** Construct the sequence. */
  public A253651() {
    super(1, new A000217(), n -> {
      if (n.compareTo(Z.ONE) <= 0) {
        return n.isZero();
      }
      for (final Z d : Jaguar.factor(n).divisors()) {
        if (Predicates.PRIME.is(d) && Predicates.TRIANGULAR.is(n.divide(d))) {
          return true;
        }
      }
      return false;
    });
  }
}
