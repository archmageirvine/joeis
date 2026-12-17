package irvine.oeis.a058;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.gf.SeriesQuotientSequence;

/**
 * A058355 Coefficients in the series (1 + x^2 + x^3 + x^5 + x^7 + x^11 + x^13 + ... )/(1 - x - x^4 - x^6 - x^8 - x^9 - x^10 - x^12 - x^14 - ... ).
 * @author Sean A. Irvine
 */
public class A058355 extends SeriesQuotientSequence {

  /** Construct the sequence. */
  public A058355() {
    super(0,
      new LambdaSequence(n -> n == 0 || Predicates.PRIME.is(n) ? Z.ONE : Z.ZERO),
      new LambdaSequence(n -> n == 0 ? Z.ONE : Predicates.PRIME.is(n) ? Z.ZERO : Z.NEG_ONE));
  }
}
