package irvine.oeis.a128;

import irvine.math.function.Functions;
import irvine.math.group.PrimitiveRoots;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A128860 Let p be the n-th odd prime; a(n) is the number of primitive roots of p which are relatively prime to p-1.
 * @author Gregory Morse
 */
public class A128860 extends LambdaSequence {

  /** Construct the sequence. */
  public A128860() {
    super(1, n -> count(Functions.PRIME.l(n + 1)));
  }

  private static Z count(final long p) {
    final PrimitiveRoots roots = new PrimitiveRoots(p);
    return Z.valueOf(roots.count(r -> Functions.GCD.l(r, p - 1) == 1));
  }
}
