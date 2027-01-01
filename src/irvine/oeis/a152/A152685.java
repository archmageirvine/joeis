package irvine.oeis.a152;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence0;
import irvine.oeis.a100.A100861;
import irvine.oeis.a118.A118930;

/**
 * A152685 Triangle read by rows, A100861(n,k) * A118930(k).
 * @author Gregory Morse
 */
public class A152685 extends Sequence0 {

  private final A100861 mA = new A100861();
  private final DirectSequence mB = DirectSequence.create(new A118930());
  private int mN = 0;
  private int mK = -1;

  @Override
  public Z next() {
    if (++mK > mN / 2) {
      ++mN;
      mK = 0;
    }
    return mA.next().multiply(mB.a(mK));
  }
}
