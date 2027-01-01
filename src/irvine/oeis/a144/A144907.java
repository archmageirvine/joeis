package irvine.oeis.a144;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A144907 a(n) = 1 if n is prime, 2 * rad(n) if four divides n and rad(n) otherwise.
 * @author Gregory Morse
 */
public class A144907 extends LambdaSequence {

  /** Construct the sequence. */
  public A144907() {
    super(1, n -> Predicates.PRIME.is(n) ? Z.ONE : Functions.RAD.z(n).shiftLeft(n % 4 == 0 ? 1 : 0));
  }
}
