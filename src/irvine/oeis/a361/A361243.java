package irvine.oeis.a361;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;

/**
 * A361243 Number of nonequivalent noncrossing cacti with n nodes up to rotation and reflection.
 * @author Gregory Morse
 */
public class A361243 extends A361242 {

  private final List<Z> mReflections = new ArrayList<>();

  @Override
  public Z next() {
    final Z rotations = super.next();
    final int n = mReflections.size();
    Z fixed = n == 0 ? Z.ONE : Z.ZERO;
    for (int j = 0; 2 * j < n; ++j) {
      fixed = fixed.add(mF.get(j).multiply(mReflections.get(n - 1 - 2 * j)));
    }
    mReflections.add(fixed);
    return rotations.add(fixed).divide2();
  }
}
