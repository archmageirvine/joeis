package irvine.oeis.a217;

import irvine.math.lattice.Lattices;
import irvine.math.z.Z;
import irvine.oeis.GreedySpiralWalk;
import irvine.oeis.Sequence1;

/**
 * A217291 Permutation of natural numbers arising from applying the walk of right triangular type-1 spiral (defined in A214230) to the data of square spiral (e.g. A214526).
 * @author Gregory Morse
 */
public class A217291 extends Sequence1 {

  private final int[][] mRuns;
  private int mRun = 0;
  private int mRemaining = 0;
  private int mX = 0;
  private int mY = 0;

  /**
   * Read square spiral labels along a periodic list of straight runs.
   * @param runs each row gives dx, dy, initial length and length increment per lap
   */
  protected A217291(final int[][] runs) {
    mRuns = runs;
  }

  /** Construct the sequence. */
  public A217291() {
    this(new int[][] {{0, -1, 1, 3}, {1, 1, 2, 3}, {-1, 0, 3, 3}});
  }

  @Override
  public Z next() {
    final int label = GreedySpiralWalk.number(Lattices.Z2, Lattices.Z2.toPoint(-mY, mX));
    while (mRemaining == 0) {
      final int[] run = mRuns[mRun % mRuns.length];
      mRemaining = run[2] + run[3] * (mRun / mRuns.length);
      ++mRun;
    }
    final int[] step = mRuns[(mRun - 1) % mRuns.length];
    mX += step[0];
    mY += step[1];
    --mRemaining;
    return Z.valueOf(label);
  }
}
