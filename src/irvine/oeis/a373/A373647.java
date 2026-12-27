package irvine.oeis.a373;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterNumberSequence;

/**
 * A373647 Positive integers that cannot be written as a sum of a practical number and a square.
 * @author Gregory Morse
 */
public class A373647 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A373647() {
    super(1, 1, n -> {
      for (long k = 0; k * k < n; ++k) {
        if (Predicates.PRACTICAL.is(n - k * k)) {
          return false;
        }
      }
      return true;
    });
  }
}
