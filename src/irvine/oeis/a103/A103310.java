package irvine.oeis.a103;

import irvine.math.group.PrimitiveRoots;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A103310 Largest prime primitive root of n that is less than n, or 0 if none exists.
 * @author Gregory Morse
 */
public class A103310 extends LambdaSequence {

  /** Construct the sequence. */
  public A103310() {
    super(0, n -> count(n));
  }

  private static Z count(final long p) {
    final PrimitiveRoots roots = new PrimitiveRoots(p);
    return Z.valueOf(roots.greatest(Predicates.PRIME::is));
  }
}
