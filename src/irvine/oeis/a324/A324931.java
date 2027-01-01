package irvine.oeis.a324;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a003.A003963;

/**
 * A324931 Integers in the list of quotients of positive integers by their product of prime indices.
 * @author Gregory Morse
 */
public class A324931 extends Sequence1 {

  private final A003963 mSource = new A003963();
  private long mN = 0;

  @Override
  public Z next() {
    while (true) {
      final Z[] qr = Z.valueOf(++mN).divideAndRemainder(mSource.next());
      if (qr[1].isZero()) {
        return qr[0];
      }
    }
  }
}
