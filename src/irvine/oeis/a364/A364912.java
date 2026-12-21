package irvine.oeis.a364;

import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A364912 Triangle read by rows where T(n,k) is the number of ways to write n as a positive linear combination of an integer partition of k.
 * @author Gregory Morse
 */
public class A364912 extends Triangle {

  @Override
  protected Z compute(final int n, final int k) {
    return IntegerPartition.iterate(k, Z.ZERO, (s, p) -> s.add(A364906.ways(p, n - k)[n - k]));
  }
}
