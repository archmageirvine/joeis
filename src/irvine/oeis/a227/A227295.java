package irvine.oeis.a227;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.RootSequence;

/**
 * A227295 G.f.: ( Sum_{n&gt;=0} 8^n*x^(n^2) )^(1/2).
 * @author Gregory Morse
 */
public class A227295 extends RootSequence {

  /** Construct the sequence. */
  public A227295() {
    super(0, new LambdaSequence(1, n -> Predicates.SQUARE.is(n) ? Z.ONE.shiftLeft(3 * Functions.SQRT.i(n)) : Z.ZERO), 1, 2);
  }
}
