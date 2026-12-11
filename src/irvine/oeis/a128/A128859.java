package irvine.oeis.a128;

import irvine.math.function.Functions;
import irvine.math.group.PrimitiveRoots;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A128859 Let p be the n-th odd prime; a(n) is the number of primitive roots of p which are &lt;= (p-1)/2.
 * @author Gregory Morse
 */
public class A128859 extends LambdaSequence {

  /** Construct the sequence. */
  public A128859() {
    super(1, n -> count(Functions.PRIME.l(n + 1)));
  }

  private static Z count(final long p) {
    final PrimitiveRoots roots = new PrimitiveRoots(p);
    return Z.valueOf(p % 4 == 1 ? roots.count() / 2 : roots.count(r -> r <= (p - 1) / 2));
  }
}
