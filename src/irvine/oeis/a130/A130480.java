package irvine.oeis.a130;

import irvine.math.z.Z;

/**
 * A130480 a(n) = lcm(b(0),b(1),b(2),...,b(n)), where b(m) = A130479(m).
 * @author Gregory Morse
 */
public class A130480 extends A130479 {

  @Override
  public Z next() {
    super.next();
    return mLcm;
  }
}
