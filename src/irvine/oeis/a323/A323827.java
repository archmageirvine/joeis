package irvine.oeis.a323;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a306.A306211;

/**
 * A323827 Apply Lenormand's "raboter" operation to A306211.
 * @author Gregory Morse
 */
public class A323827 extends Sequence1 {

  private final A306211 mSeq = new A306211();
  private Z mPrevious = mSeq.next();

  @Override
  public Z next() {
    while (true) {
      final Z t = mSeq.next();
      if (t.equals(mPrevious)) {
        return t;
      }
      mPrevious = t;
    }
  }
}
