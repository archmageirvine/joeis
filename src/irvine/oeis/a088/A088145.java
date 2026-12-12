package irvine.oeis.a088;

import irvine.math.function.Functions;
import irvine.math.group.PrimitiveRoots;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A088145 Let p = prime(n); then a(n) = (Sum(primitive roots of p) - moebius(p-1))/p.
 * @author Gregory Morse
 */
public class A088145 extends LambdaSequence {

  /** Construct the sequence. */
  public A088145() {
    super(1, n -> count(Functions.PRIME.l(n)));
  }

  private static Z count(final long p) {
    final PrimitiveRoots roots = new PrimitiveRoots(p);
    return roots.sum(1).subtract(Functions.MOBIUS.l(p - 1)).divide(p);
  }
}
