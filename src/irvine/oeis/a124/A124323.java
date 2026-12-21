package irvine.oeis.a124;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.a000.A000296;
import irvine.oeis.triangle.Triangle;

/**
 * A124323 Triangle read by rows: T(n,k) is the number of partitions of an n-set having k singleton blocks (0&lt;=k&lt;=n).
 * @author Gregory Morse
 */
public class A124323 extends Triangle {

  private final DirectSequence mNoSingletons = DirectSequence.forceCreate(0, new A000296());

  @Override
  protected Z compute(final int n, final int k) {
    return Binomial.binomial(n, k).multiply(mNoSingletons.a(n - k));
  }
}
