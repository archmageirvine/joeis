package irvine.oeis.a227;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.RootSequence;

/**
 * A227294 G.f.: ( Sum_{n&gt;=0} 8^n*x^(n^2) )^(1/4).
 * @author Gregory Morse
 */
public class A227294 extends RootSequence {

  /** Construct the sequence. */
  public A227294() {
    super(0, new LambdaSequence(1, n -> Predicates.SQUARE.is(n) ? Z.ONE.shiftLeft(3 * Functions.SQRT.i(n)) : Z.ZERO), 1, 4);
  }
}
