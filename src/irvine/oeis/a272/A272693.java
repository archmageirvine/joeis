package irvine.oeis.a272;

import irvine.math.z.Z;
import irvine.oeis.a108.A108618;

/**
 * A272693 a(0)=0; thereafter, a(n) = (A108618(n-1)-3*A108619(n))/2.
 * @author Gregory Morse
 */
public class A272693 extends A108618 {

  private boolean mFirst = true;

  @Override
  protected Z select(final Z a, final Z b) {
    return a.subtract(b.multiply(3)).divide2();
  }

  @Override
  public Z next() {
    if (mFirst) {
      mFirst = false;
      return Z.ZERO;
    }
    return super.next();
  }
}
