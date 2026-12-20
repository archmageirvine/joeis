package irvine.oeis.a229;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000217;

/**
 * A229909 Triangular numbers t such that the following are three triangular numbers: x, y, x+y, where x and y are distances from t to the two nearest squares.
 * @author Georg Fischer
 */
public class A229909 extends FilterSequence {

  /** Construct the sequence. */
  public A229909() {
    super(1, new A000217().skip(1), t -> {
      final Z r = t.subtract(1).sqrt();
      final Z gap = r.multiply2().add(1);
      final Z x = t.subtract(r.square());
      return Predicates.TRIANGULAR.is(gap) && Predicates.TRIANGULAR.is(x) && Predicates.TRIANGULAR.is(gap.subtract(x));
    });
  }
}
