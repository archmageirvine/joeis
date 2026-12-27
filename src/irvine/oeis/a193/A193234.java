package irvine.oeis.a193;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.RootSequence;

/**
 * A193234 G.f.: A(x) = ( 1 + Sum_{n&gt;=1} 2*(-2)^n * x^(n^2) )^(-1/2).
 * @author Gregory Morse
 */
public class A193234 extends RootSequence {

  /** Construct the sequence. */
  public A193234() {
    super(0, new LambdaSequence(1, n -> Predicates.SQUARE.is(n) ? Z.valueOf(-2).pow(Functions.SQRT.i(n)).multiply2() : Z.ZERO), -1, 2);
  }
}
