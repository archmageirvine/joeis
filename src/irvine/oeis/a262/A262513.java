package irvine.oeis.a262;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a049.A049820;
import irvine.oeis.a060.A060990;

/**
 * A262513 Numbers where A049820 takes a unique value; numbers n for which A060990(A049820(n)) = 1.
 * @author Gregory Morse
 */
public class A262513 extends Sequence1 {

  private final DirectSequence mCount = DirectSequence.create(0, new A060990());
  private final A049820 mSource = new A049820();
  private long mN;

  @Override
  public Z next() {
    do {
      ++mN;
    } while (!mCount.a(mSource.next()).isOne());
    return Z.valueOf(mN);
  }
}
