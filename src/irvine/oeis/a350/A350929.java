package irvine.oeis.a350;

import irvine.math.z.Z;
import irvine.oeis.a095.A095258;

/**
 * A350929 a(n) = A350928(n)/A095258(n).
 * @author Gregory Morse
 */
public class A350929 extends A095258 {

  @Override
  public Z next() {
    final Z d = super.next();
    return mSum.divide(d);
  }
}
