package irvine.oeis.a065;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a007.A007305;
import irvine.oeis.a047.A047679;

/**
 * A065937 a(n) is the integer (reduced squarefree) under the square root obtained when the inverse of Minkowski's question mark function is applied to the n-th ratio A007305(n+1)/A047679(n-1) in the full Stern-Brocot tree and zero when it results a rational value.
 * @author Gregory Morse
 */
public class A065937 extends Sequence1 {

  private final Sequence mNum = new A007305().skip(2);
  private final Sequence mDen = new A047679();

  @Override
  public Z next() {
    return A065936.radicand(mNum.next(), mDen.next());
  }
}
