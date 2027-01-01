package irvine.oeis.a095;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A095169 Leading diagonal of the triangle A095167.
 * @author Gregory Morse
 */
public class A095169 extends Sequence1 {

  private final A095167 mSeq = new A095167();
  private long mN = 0;

  @Override
  public Z next() {
    mSeq.skip(mN++);
    return mSeq.next();
  }
}
