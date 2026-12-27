package irvine.oeis.a356;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a005.A005132;

/**
 * A356870 a(n) = (A005132(2*n-1) + A005132(2*n))/4.
 * @author Gregory Morse
 */
public class A356870 extends Sequence1 {

  private final Sequence mSeq = new A005132().skip();

  @Override
  public Z next() {
    return mSeq.next().add(mSeq.next()).divide(4);
  }
}
