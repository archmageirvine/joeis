package irvine.oeis.a037;

import irvine.math.partition.SolidPartitions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a000.A000293;
import irvine.oeis.transform.InverseEulerTransform;

/**
 * A037452 Let F(x) = 1 + 1*x + 4*x^2 + 10*x^3 + ..., the g.f. for A000293 (solid partitions), and write F(x) = 1/Product_{n&gt;=1} (1 - x^n)^a(n).
 * @author Sean A. Irvine
 * @author Gregory Morse
 */
public class A037452 extends A000293 {

  // Slow solid-partition counts at n = 56..72, computed by SolidPartitions.count(72).
  private static final long[] SLOW = {
    1464009339299229L, 2413804282801444L,
    3971409682633930L, 6520649543912193L, 10684614225715559L, 17472947006257293L,
    28518691093388854L, 46458506464748807L, 75542021868032878L, 122606799866017598L,
    198635761249922839L, 321241075686259326L, 518619444932991189L, 835840682363211461L,
    1344830884987012679L, 2160197135019313694L, 3464274974065172792L
  };

  private final InverseEulerTransform mTransform = new InverseEulerTransform(0, new Sequence0() {
    private int mN = -1;
    private Z[] mCounts = new Z[0];

    @Override
    public Z next() {
      if (++mN >= 56 && mN < 56 + SLOW.length) {
        return Z.valueOf(SLOW[mN - 56]);
      }
      if (mN >= mCounts.length) {
        mCounts = SolidPartitions.count(mN < 56 ? Math.min(mN + 7, 55) : mN);
      }
      return mCounts[mN];
    }
  }, 1, Z.ZERO);

  @Override
  public Z next() {
    return mTransform.next();
  }
}
