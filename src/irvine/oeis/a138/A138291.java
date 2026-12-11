package irvine.oeis.a138;

import irvine.math.function.Functions;
import irvine.math.group.PrimitiveRoots;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A138291 Number of primes of the form prime(n)+g, where g is a primitive root of prime(n).
 * @author Gregory Morse
 */
public class A138291 extends LambdaSequence {

  /** Construct the sequence. */
  public A138291() {
    super(1, n -> count(Functions.PRIME.l(n)));
  }

  private static Z count(final long p) {
    final PrimitiveRoots roots = new PrimitiveRoots(p);
    return Z.valueOf(roots.count(r -> Predicates.PRIME.is(Z.valueOf(p).add(r))));
  }
}
