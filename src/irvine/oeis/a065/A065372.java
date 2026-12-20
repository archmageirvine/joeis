package irvine.oeis.a065;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A065372 a(n) = A065371(A065371(n)).
 * @author Sean A. Irvine
 */
public class A065372 extends Sequence1 {

  private final A065371 mSeq = new A065371();

  @Override
  public Z next() {
    return mSeq.a(mSeq.next());
  }
}
