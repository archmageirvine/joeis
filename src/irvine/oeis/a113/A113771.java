package irvine.oeis.a113;

import irvine.math.function.Functions;
import irvine.math.group.PrimitiveRoots;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A113771 Largest gap between primitive roots of n-th prime.
 * @author Gregory Morse
 */
public class A113771 extends LambdaSequence {

  /** Construct the sequence. */
  public A113771() {
    super(1, n -> count(Functions.PRIME.l(n)));
  }

  private static Z count(final long p) {
    final PrimitiveRoots roots = new PrimitiveRoots(p);
    return Z.valueOf(roots.maxGap());
  }
}
