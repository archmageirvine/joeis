package irvine.oeis.a034;

import irvine.math.z.Z;
import irvine.oeis.LinearCodeCounts;
import irvine.oeis.Sequence1;

/**
 * A034350 Number of indecomposable binary [ n,3 ] codes without 0 columns.
 * @author Gregory Morse
 */
public class A034350 extends Sequence1 {

  private final LinearCodeCounts mMatroids = new LinearCodeCounts(2, false);
  private final int mRank;
  private int mN = 0;

  protected A034350(final int rank) {
    mRank = rank;
  }

  /** Construct the sequence. */
  public A034350() {
    this(3);
  }

  @Override
  public Z next() {
    return mMatroids.connected(++mN, mRank);
  }
}
