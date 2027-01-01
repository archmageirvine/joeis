package irvine.oeis.a112;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000217;

/**
 * A112353 Triangular numbers that are the sum of three distinct positive triangular numbers.
 * @author Gregory Morse
 */
public class A112353 extends FilterSequence {

  /** Construct the sequence. */
  public A112353() {
    super(1, new A000217(), (k, n) -> {
      for (int i = 1; i < k; ++i) {
        final Z m = n.subtract(Functions.TRIANGULAR.z(i));
        for (int j = i + 1; j < k; ++j) {
          final Z t = Functions.TRIANGULAR.z(j);
          if (t.multiply2().compareTo(m) >= 0) {
            break;
          }
          if (Predicates.TRIANGULAR.is(m.subtract(t))) {
            return true;
          }
        }
      }
      return false;
    });
  }
}
