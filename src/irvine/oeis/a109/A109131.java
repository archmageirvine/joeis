package irvine.oeis.a109;

import irvine.math.predicate.Predicates;
import irvine.oeis.a111.A111592;

/**
 * A109131 Admirable numbers such that the subtracted divisor is a triangular number.
 * @author Gregory Morse
 */
public class A109131 extends A111592 {

  @Override
  protected boolean accept(final long n, final long sum) {
    final long d = divisor(n, sum);
    return d != 0 && Predicates.TRIANGULAR.is(d);
  }
}
