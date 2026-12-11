package irvine.oeis.a088;

import irvine.math.function.Functions;
import irvine.math.group.PrimitiveRoots;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A088144 Sum of primitive roots of n-th prime.
 * @author Gregory Morse
 */
public class A088144 extends LambdaSequence {

  /** Construct the sequence. */
  public A088144() {
    super(1, n -> count(Functions.PRIME.l(n)));
  }

  private static Z count(final long p) {
    final PrimitiveRoots roots = new PrimitiveRoots(p);
    return roots.sum(1);
  }
}
