package irvine.oeis.a343;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A343457 a(n) = A343376(A343456(n)+1) for n &gt;= 1.
 * @author Gregory Morse
 */
public class A343457 extends Sequence1 {

  private final A343376 mSeq = new A343376();
  private long mIndex = -1;

  @Override
  public Z next() {
    while (true) {
      final Z t = mSeq.next();
      if (++mIndex > 0 && t.mod(mIndex) == 0) {
        return t.divide(mIndex);
      }
    }
  }
}
