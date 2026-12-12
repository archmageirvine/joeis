package irvine.oeis.a359;

import irvine.math.predicate.Predicates;
import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.InversePowerProduct;

/**
 * A359177 Product_{n&gt;=1} (1 + a(n) * x^n) = 1 + Sum_{n&gt;=1} prime(n) * x^prime(n).
 * @author Gregory Morse
 */
public class A359177 extends InversePowerProduct {

  /** Construct the sequence. */
  public A359177() {
    super(Series.create(new LambdaSequence(n -> n == 0 ? Z.ONE : Predicates.PRIME.is(n) ? Z.valueOf(n) : Z.ZERO)), false, (n, q) -> integer(q));
  }
}
