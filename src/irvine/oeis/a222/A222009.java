package irvine.oeis.a222;

import irvine.math.function.Functions;
import irvine.math.group.PrimitiveRoots;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A222009 (Product(primitive roots of p) - 1)/p, where p = prime(n) and n &gt; 2.
 * @author Gregory Morse
 */
public class A222009 extends LambdaSequence {

  /** Construct the sequence. */
  public A222009() {
    super(3, n -> count(Functions.PRIME.l(n)));
  }

  private static Z count(final long p) {
    final PrimitiveRoots roots = new PrimitiveRoots(p);
    return roots.product().subtract(1).divide(p);
  }
}
