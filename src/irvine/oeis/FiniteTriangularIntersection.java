package irvine.oeis;

import java.util.function.LongFunction;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;

/**
 * Finite intersections with the triangular numbers.
 * @author Gregory Morse
 */
public class FiniteTriangularIntersection extends FiniteSequence {

  /**
   * Construct the sequence.
   * @param offset sequence offset
   * @param count number of terms in the intersection
   * @param start starting index of the other sequence
   * @param function other sequence
   * @param indices return the indices rather than distinct values
   */
  protected FiniteTriangularIntersection(final int offset, final int count, final long start, final LongFunction<Z> function, final boolean indices) {
    super(offset, FINITE, new Z[0]);
    Z previous = null;
    for (long k = start; size() < count; ++k) {
      final Z t = function.apply(k);
      if (Predicates.TRIANGULAR.is(t) && (indices || !t.equals(previous))) {
        add(indices ? Z.valueOf(k) : t);
        previous = t;
      }
    }
  }
}
