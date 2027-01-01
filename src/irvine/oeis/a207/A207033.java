package irvine.oeis.a207;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a096.A096541;

/**
 * A207033 Total number of parts &gt;= 3 in all partitions of n.
 * @author Gregory Morse
 */
public class A207033 extends Sequence1 {

  private final A096541 mParts = new A096541();
  private int mN;
  private final Z[] mTwos = {Z.ZERO, Z.ZERO};

  /** Construct the sequence. */
  public A207033() {
    mParts.next();
  }

  @Override
  public Z next() {
    ++mN;
    mTwos[mN & 1] = mTwos[mN & 1].add(Functions.PARTITIONS.z(mN - 2));
    return mParts.next().subtract(mTwos[mN & 1]);
  }
}
