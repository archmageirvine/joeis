package irvine.oeis.a219;

import irvine.math.function.Functions;
import irvine.math.group.PrimitiveRoots;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A219028 Number of non-primitive roots for prime(n), less than prime(n).
 * @author Gregory Morse
 */
public class A219028 extends LambdaSequence {

  /** Construct the sequence. */
  public A219028() {
    super(1, n -> count(Functions.PRIME.l(n)));
  }

  private static Z count(final long p) {
    final PrimitiveRoots roots = new PrimitiveRoots(p);
    return Z.valueOf(p - 1 - roots.count());
  }
}
