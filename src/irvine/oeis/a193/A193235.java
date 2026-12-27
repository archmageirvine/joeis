package irvine.oeis.a193;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.RootSequence;

/**
 * A193235 G.f.: A(x) = ( Sum_{n&gt;=0} (-4)^n * x^(n^2) )^(-1/2).
 * @author Gregory Morse
 */
public class A193235 extends RootSequence {

  /** Construct the sequence. */
  public A193235() {
    super(0, new LambdaSequence(1, n -> Predicates.SQUARE.is(n) ? Z.valueOf(-4).pow(Functions.SQRT.i(n)) : Z.ZERO), -1, 2);
  }
}
