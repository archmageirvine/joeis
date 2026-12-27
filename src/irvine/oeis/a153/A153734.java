package irvine.oeis.a153;

import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.a215.A215366;

/**
 * A153734 Triangle T(n,k): T(n,k) gives the A153452(m_k) such that A056239(m_k) = n, [1&lt;=k&lt;=A000041(n)], sorted by m_k, read by rows. Sequence A060240 is this sequence's permutation.
 * @author Gregory Morse
 */
public class A153734 extends A215366 {

  @Override
  protected Z entry(final int n, final int[] p, final Z h) {
    return IntegerPartition.numStandardYoungTableaux(p);
  }
}
