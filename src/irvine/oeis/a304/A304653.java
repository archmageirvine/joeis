package irvine.oeis.a304;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A304653 a(n) = (-1)^Omega(n) if n is not a perfect power &gt; 1, and 0 otherwise.
 * @author Gregory Morse
 */
public class A304653 extends LambdaSequence {

  /** Construct the sequence. */
  public A304653() {
    super(1, n -> n > 1 && Predicates.POWER.is(n) ? Z.ZERO : Functions.LIOUVILLE_LAMBDA.z(n));
  }
}
