package irvine.oeis.a390;

import java.util.ArrayDeque;
import java.util.Queue;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a078.A078521;

/**
 * A390313 Irregular triangle where row n lists the counts of types k for which the number of partitions of n into an even number of distinct parts equals the number of partitions of n into an odd number of distinct parts, assuming k types of each part. Each row starts with zero.
 * @author Gregory Morse
 */
public class A390313 extends Sequence1 {

  private final A078521 mTriangle = new A078521();
  private final Queue<Z> mRoots = new ArrayDeque<>();
  private int mN = 1;

  @Override
  public Z next() {
    if (mRoots.isEmpty()) {
      mTriangle.next(); // Constant coefficient
      if (mN == 1) {
        mTriangle.skip(3);
      }
      final Z[] row = new Z[++mN];
      for (int i = 0; i < mN; ++i) {
        row[i] = mTriangle.next();
      }
      mRoots.add(Z.ZERO);
      // Once every Horner partial sum has the leading sign, this
      // remains true at every larger argument, ruling out more roots.
      for (Z k = Z.ONE; ; k = k.add(1)) {
        Z value = row[mN - 1];
        boolean done = true;
        for (int i = mN - 2; i >= 0; --i) {
          value = value.multiply(k).add(row[i]);
          done &= value.signum() == row[mN - 1].signum();
        }
        if (value.isZero()) {
          mRoots.add(k);
        }
        if (done) {
          break;
        }
      }
    }
    return mRoots.remove();
  }
}
