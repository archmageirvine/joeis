package irvine.oeis.a123;

import irvine.math.function.Functions;
import irvine.math.group.PrimitiveRoots;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A123475 Product of the primitive roots of prime(n).
 * @author Gregory Morse
 */
public class A123475 extends LambdaSequence {

  /** Construct the sequence. */
  public A123475() {
    super(1, n -> count(Functions.PRIME.l(n)));
  }

  private static Z count(final long p) {
    final PrimitiveRoots roots = new PrimitiveRoots(p);
    return roots.product();
  }
}
