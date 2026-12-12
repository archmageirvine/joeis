package irvine.oeis.a348;

import irvine.math.predicate.Predicates;
import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.InversePowerProduct;

/**
 * A348127 Product_{n&gt;=1} 1 / (1 - a(n)*x^n) = 1 + Sum_{n&gt;=1} x^prime(n).
 * @author Gregory Morse
 */
public class A348127 extends InversePowerProduct {

  /** Construct the sequence. */
  public A348127() {
    super(Series.create(new LambdaSequence(n -> n == 0 ? Z.ONE : Predicates.PRIME.is(n) ? Z.ONE : Z.ZERO)), true, (n, q) -> integer(q));
  }
}
