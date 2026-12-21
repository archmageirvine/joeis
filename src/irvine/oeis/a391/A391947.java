package irvine.oeis.a391;

import irvine.math.z.Z;

/**
 * A391947 Numbers k such that A003415(k) == A276085(k) (mod 2310) and A003415(k+1) == A276085(k+1) (mod 2310), where A003415 is the arithmetic derivative and A276085 is the primorial base log-function.
 * @author Gregory Morse
 */
public class A391947 extends A391864 {

  private Z mLast = super.next();

  @Override
  public Z next() {
    while (true) {
      final Z t = mLast;
      mLast = super.next();
      if (t.add(1).equals(mLast)) {
        return t;
      }
    }
  }
}
