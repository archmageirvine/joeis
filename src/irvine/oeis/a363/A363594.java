package irvine.oeis.a363;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a359.A359804;

/**
 * A363594 Half the even term following each pair of consecutive odd terms in A359804.
 * @author Gregory Morse
 */
public class A363594 extends Sequence1 {

  private final A363593 mPositions = new A363593();
  private final DirectSequence mSource = DirectSequence.create(new A359804());

  @Override
  public Z next() {
    return mSource.a(mPositions.next().add(2)).divide2();
  }
}
