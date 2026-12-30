package irvine.oeis.a375;

import irvine.math.z.Z;

/**
 * A375791 a(n) = A375516(n+1) / A375516(n).
 * @author Gregory Morse
 */
public class A375791 extends A375516 {

  private long mIndex = 0;

  @Override
  public Z next() {
    final Z d = super.next();
    ++mIndex;
    final long r = mIndex - d.mod(mIndex);
    return d.add(r).divide(r);
  }
}
