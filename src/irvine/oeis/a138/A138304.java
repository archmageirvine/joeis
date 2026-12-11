package irvine.oeis.a138;

import irvine.math.function.Functions;
import irvine.math.group.PrimitiveRoots;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A138304 Number of prime primitive roots of prime(n).
 * @author Gregory Morse
 */
public class A138304 extends LambdaSequence {

  /** Construct the sequence. */
  public A138304() {
    super(1, n -> count(Functions.PRIME.l(n)));
  }

  private static Z count(final long p) {
    final PrimitiveRoots roots = new PrimitiveRoots(p);
    return Z.valueOf(roots.count(Predicates.PRIME::is));
  }
}
