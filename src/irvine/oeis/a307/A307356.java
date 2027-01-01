package irvine.oeis.a307;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A307356 a(n) is the number of 2's in row n of triangle A307239.
 * @author Gregory Morse
 */
public class A307356 extends Sequence0 {

  private final List<Z> mHalf = new ArrayList<>();
  private int mN = -1;

  @Override
  public Z next() {
    // Update A307239 from right to left, using symmetry at the middle.
    if (++mN == 0) {
      mHalf.add(Z.ONE);
      return Z.ZERO;
    }
    if ((mN & 1) == 0) {
      mHalf.add(mHalf.get(mHalf.size() - 1));
    }
    int count = 0;
    for (int k = mN / 2; k > 0; --k) {
      final Z v = Functions.RAD.z(mHalf.get(k - 1).add(mHalf.get(k)));
      mHalf.set(k, v);
      if (Z.TWO.equals(v)) {
        count += 2 * k == mN ? 1 : 2;
      }
    }
    return Z.valueOf(count);
  }
}
