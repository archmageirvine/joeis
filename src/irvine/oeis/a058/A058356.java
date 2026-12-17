package irvine.oeis.a058;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.gf.SeriesQuotientSequence;

/**
 * A058356 Coefficients in the series (1 + 2x^2 + 3x^3 + 5x^5 + 7x^7 + 11x^11 + 13x^13 + ... )/(1 - x - 4x^4 - 6x^6 - 8x^8 - 9x^9 - 10x^10 - 12x^12 - 14x^14 - ... ).
 * @author Sean A. Irvine
 */
public class A058356 extends SeriesQuotientSequence {

  /** Construct the sequence. */
  public A058356() {
    super(0,
      new LambdaSequence(n -> n == 0 ? Z.ONE : Predicates.PRIME.is(n) ? Z.valueOf(n) : Z.ZERO),
      new LambdaSequence(n -> n == 0 ? Z.ONE : Predicates.PRIME.is(n) ? Z.ZERO : Z.valueOf(-n)));
  }
}
