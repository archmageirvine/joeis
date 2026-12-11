package irvine.oeis.a219;

import irvine.math.function.Functions;
import irvine.math.group.PrimitiveRoots;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A219429 Highest prime primitive root (less than p) for the n-th prime p. (or 0 if none exists).
 * @author Gregory Morse
 */
public class A219429 extends LambdaSequence {

  /** Construct the sequence. */
  public A219429() {
    super(1, n -> count(Functions.PRIME.l(n)));
  }

  private static Z count(final long p) {
    final PrimitiveRoots roots = new PrimitiveRoots(p);
    return Z.valueOf(roots.greatest(Predicates.PRIME::is));
  }
}
