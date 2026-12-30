package irvine.oeis.a119;

import java.util.TreeSet;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a000.A000961;

/**
 * A119648 Orders for which there is more than one simple group.
 * @author Gregory Morse
 */
public class A119648 extends Sequence1 {

  private final TreeSet<Z> mOrders = new TreeSet<>();
  private Z mLimit = Z.ONE;
  private boolean mFirst = true;

  @Override
  public Z next() {
    if (mFirst) {
      mFirst = false;
      return Functions.FACTORIAL.z(8).divide2(); // A8 and PSL(3,4)
    }
    while (mOrders.isEmpty()) {
      final Z low = mLimit;
      mLimit = mLimit.shiftLeft(16);
      final A000961 powers = new A000961();
      powers.next();
      for (Z q = powers.next(); q.pow(9).compareTo(mLimit) <= 0; q = powers.next()) {
        if (q.isOdd()) {
          // B_n(q) and C_n(q) have the same order for n >= 3.
          Z order = Z.ONE;
          for (int n = 1; order.compareTo(mLimit.multiply2()) <= 0; ++n) {
            order = order.multiply(q.pow(2L * n - 1)).multiply(q.pow(2L * n).subtract(1));
            if (n >= 3 && order.divide2().compareTo(low) > 0 && order.divide2().compareTo(mLimit) <= 0) {
              mOrders.add(order.divide2());
            }
          }
        }
      }
    }
    return mOrders.pollFirst();
  }
}
