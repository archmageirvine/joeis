package irvine.oeis.a363;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A363051 a(n) = Sum_{b=0..floor(sqrt(n/2)), n-b^2 is square} b.
 * @author Gregory Morse
 */
public class A363051 extends LambdaSequence {

  /** Construct the sequence. */
  public A363051() {
    super(1, n -> Integers.SINGLETON.sum(1, Functions.SQRT.l(n / 2), k -> Predicates.SQUARE.is(n - k * k) ? Z.valueOf(k) : Z.ZERO));
  }
}
