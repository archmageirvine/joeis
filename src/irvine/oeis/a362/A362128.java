package irvine.oeis.a362;

import irvine.math.z.Z;
import irvine.oeis.a360.A360179;

/**
 * A362128 Indices of records in A360179.
 * @author Gregory Morse
 */
public class A362128 extends A360179 {

  private int mMax = 0;

  @Override
  public Z next() {
    int t;
    do {
      t = nextNovel();
    } while (t <= mMax);
    mMax = t;
    return Z.valueOf(position());
  }
}
