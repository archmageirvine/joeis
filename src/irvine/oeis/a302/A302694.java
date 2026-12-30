package irvine.oeis.a302;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A302694 a(n) is the smallest integer k such that A002828(k*n) = 3.
 * @author Gregory Morse
 */
public class A302694 extends Sequence1 {

  private long mN = 0;

  @Override
  public Z next() {
    ++mN;
    long k = 1;
    while (!Predicates.SUM_OF_3_SQUARES.is(Math.multiplyExact(mN, k))) {
      ++k;
    }
    return Z.valueOf(k);
  }
}
