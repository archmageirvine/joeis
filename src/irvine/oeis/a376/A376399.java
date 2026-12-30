package irvine.oeis.a376;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a276.A276076;

/**
 * A376399 a(0) = 1, and for n &gt; 0, a(n) is the least k such that A276075(k) = a(n-1) + A276075(a(n-1)), where A276075 is the factorial base log-function.
 * @author Gregory Morse
 */
public class A376399 extends Sequence0 {

  private final A276076 mExp = new A276076();
  private Z mSum = Z.ZERO;

  @Override
  public Z next() {
    final Z term = mExp.a(mSum);
    mSum = mSum.add(term);
    return term;
  }
}
