package irvine.oeis.a227;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.RootSequence;

/**
 * A227315 G.f.: sqrt(1 + 2*Sum_{n&gt;=1} 2^n*x^(n^2)).
 * @author Gregory Morse
 */
public class A227315 extends RootSequence {

  /** Construct the sequence. */
  public A227315() {
    super(0, new LambdaSequence(1, n -> Predicates.SQUARE.is(n) ? Z.ONE.shiftLeft(Functions.SQRT.i(n) + 1) : Z.ZERO), 1, 2);
  }
}
