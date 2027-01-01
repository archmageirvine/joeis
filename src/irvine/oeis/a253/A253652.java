package irvine.oeis.a253;

import irvine.factor.factor.Jaguar;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000217;

/**
 * A253652 Triangular numbers that are the product of a triangular number and an oblong number.
 * @author Gregory Morse
 */
public class A253652 extends FilterSequence {

  /** Construct the sequence. */
  public A253652() {
    super(1, new A000217(), n -> {
      if (n.compareTo(Z.ONE) <= 0) {
        return n.isZero();
      }
      for (final Z d : Jaguar.factor(n).divisors()) {
        if (Predicates.TRIANGULAR.is(d) && n.divide(d).multiply(4).add(1).isSquare()) {
          return true;
        }
      }
      return false;
    });
  }
}
