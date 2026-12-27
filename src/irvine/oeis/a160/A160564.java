package irvine.oeis.a160;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a368.A368091;

/**
 * A160564 Sum of products of factorials of parts times the factorial of the number of parts in all integer partitions of n.
 * @author Gregory Morse
 */
public class A160564 extends A368091 {

  private int mRow = -1;

  @Override
  protected Z weight(final int part) {
    return Functions.FACTORIAL.z(part);
  }

  @Override
  public Z next() {
    ++mRow;
    Z sum = Z.ZERO;
    for (int k = 0; k <= mRow; ++k) {
      sum = sum.add(super.next().multiply(Functions.FACTORIAL.z(k)));
    }
    return sum;
  }
}
