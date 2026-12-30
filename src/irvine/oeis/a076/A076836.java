package irvine.oeis.a076;

import irvine.math.z.Z;
import irvine.oeis.LinearCodeCounts;
import irvine.oeis.Sequence1;

/**
 * A076836 Number of inequivalent indecomposable binary linear [n,k] codes with no column of zeros of any dimension k &lt;= n.
 * @author Gregory Morse
 */
public class A076836 extends Sequence1 {

  private final LinearCodeCounts mMatroids;
  private int mN = 0;

  protected A076836(final boolean simple) {
    mMatroids = new LinearCodeCounts(2, simple);
  }

  /** Construct the sequence. */
  public A076836() {
    this(false);
  }

  @Override
  public Z next() {
    ++mN;
    Z sum = Z.ZERO;
    for (int k = 1; k <= mN; ++k) {
      sum = sum.add(mMatroids.connected(mN, k));
    }
    return sum;
  }
}
