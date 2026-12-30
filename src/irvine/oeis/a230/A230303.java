package irvine.oeis.a230;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A230303 Let M(1)=0 and for n &gt;= 2, let B(n)=M(ceiling(n/2))+M(floor(n/2))+2, M(n)=2^B(n)+M(floor(n/2))+1; sequence gives M(n).
 * @author Gregory Morse
 */
public class A230303 extends Sequence1 {

  private Z m(final int n) {
    if (n == 1) {
      return Z.ZERO;
    }
    final Z lo = m(n / 2);
    final Z hi = (n & 1) == 0 ? lo : m(n / 2 + 1);
    return Z.FOUR.shiftLeft(lo.add(hi).longValueExact()).add(lo).add(1);
  }

  private int mN = 0;

  @Override
  public Z next() {
    return m(++mN);
  }
}
