package irvine.oeis.a163;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.HilbertCycles;
import irvine.oeis.Sequence0;

/**
 * A163894 The least i for which A163355^n(i) is not equal to i, 0 if no such i exists, i.e., when A163355^n = A001477.
 * @author Gregory Morse
 */
public class A163894 extends Sequence0 {

  private final List<Z> mOrders = new ArrayList<>();
  private final List<Long> mPositions = new ArrayList<>();
  private Z mOrder = Z.ONE;
  private long mPosition = -1;
  private long mN = -1;

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ZERO;
    }
    final Z exponent = Z.valueOf(mN);
    for (int k = 0; k < mOrders.size(); ++k) {
      if (!exponent.mod(mOrders.get(k)).isZero()) {
        return Z.valueOf(mPositions.get(k));
      }
    }
    // Only an increase of the prefix lcm can move the first non-fixed position.
    do {
      final Z period = Z.valueOf(HilbertCycles.length(++mPosition));
      if (!mOrder.mod(period).isZero()) {
        mOrder = mOrder.lcm(period);
        mOrders.add(mOrder);
        mPositions.add(mPosition);
      }
    } while (exponent.mod(mOrder).isZero());
    return Z.valueOf(mPosition);
  }
}
