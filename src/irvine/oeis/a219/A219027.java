package irvine.oeis.a219;

import irvine.math.group.PrimitiveRoots;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A219027 Number of non-primitive roots for n, less than n.
 * @author Gregory Morse
 */
public class A219027 extends LambdaSequence {

  /** Construct the sequence. */
  public A219027() {
    super(1, n -> count(n));
  }

  private static Z count(final long p) {
    final PrimitiveRoots roots = new PrimitiveRoots(p);
    return Z.valueOf(p - 1 - roots.count());
  }
}
