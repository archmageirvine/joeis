package irvine.oeis.a104;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a000.A000796;

/**
 * A104865 Length of sections with the same initial and final digits in the decimal expansion of Pi.
 * @author Gregory Morse
 */
public class A104865 extends Sequence1 {

  private final A000796 mPi = new A000796();

  @Override
  public Z next() {
    final Z first = mPi.next();
    long length = 2;
    while (!first.equals(mPi.next())) {
      ++length;
    }
    return Z.valueOf(length);
  }
}
