package irvine.oeis.a342;

import irvine.math.z.Z;
import irvine.oeis.a130.A130897;

/**
 * A342188 Numbers k such that both k and k+1 are not exponentially squarefree numbers.
 * @author Gregory Morse
 */
public class A342188 extends A130897 {

  private Z mPrev = super.next();

  @Override
  public Z next() {
    while (true) {
      final Z p = mPrev;
      mPrev = super.next();
      if (p.add(1).equals(mPrev)) {
        return p;
      }
    }
  }
}
