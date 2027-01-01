package irvine.oeis.a182;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a001.A001006;

/**
 * A182013 Triangle of partial sums of Motzkin numbers.
 * @author Gregory Morse
 */
public class A182013 extends Sequence0 {

  private final A001006 mSeq = new A001006();
  private final List<Z> mSums = new ArrayList<>();
  private Z mSum = Z.ZERO;
  private int mK;

  @Override
  public Z next() {
    if (mK == mSums.size()) {
      mSums.add(mSum);
      mSum = mSum.add(mSeq.next());
      mK = 0;
    }
    return mSum.subtract(mSums.get(mK++));
  }
}
