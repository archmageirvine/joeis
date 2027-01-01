package irvine.oeis.a375;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a171.A171397;

/**
 * A375523 a(n) = numerator of Sum_{i=1..n} 1/A171397(i).
 * @author Gregory Morse
 */
public class A375523 extends Sequence1 {

  private final Sequence mSeq = new A171397().skip();
  protected Q mSum = Q.ZERO;

  @Override
  public Z next() {
    mSum = mSum.add(new Q(1, mSeq.next()));
    return mSum.num();
  }
}
