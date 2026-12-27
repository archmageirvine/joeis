package irvine.oeis.a007;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a326.A326363;

/**
 * A007363 Maximal self-dual antichains on n points.
 * @author Gregory Morse
 */
public class A007363 extends Sequence1 {

  private final A326363 mSeq = new A326363();

  @Override
  public Z next() {
    return mSeq.next().subtract(1);
  }
}
