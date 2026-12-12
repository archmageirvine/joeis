package irvine.oeis.a121;

import irvine.math.group.PrimitiveRoots;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A121380 Sums of primitive roots for n (or 0 if n has no primitive roots).
 * @author Gregory Morse
 */
public class A121380 extends LambdaSequence {

  /** Construct the sequence. */
  public A121380() {
    super(1, n -> count(n));
  }

  private static Z count(final long p) {
    final PrimitiveRoots roots = new PrimitiveRoots(p);
    return roots.sum(1);
  }
}
