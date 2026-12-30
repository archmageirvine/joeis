package irvine.oeis.a156;

import irvine.math.z.Z;
import irvine.oeis.a000.A000002;

/**
 * A156257 Digit of runs of length 2 in the Kolakoski sequence A000002: a(n) = A000002(A078649(n)).
 * @author Gregory Morse
 */
public class A156257 extends A000002 {

  private boolean mOdd = false;

  @Override
  public Z next() {
    do {
      mOdd = !mOdd;
    } while (super.next().isOne());
    return mOdd ? Z.ONE : Z.TWO;
  }
}
