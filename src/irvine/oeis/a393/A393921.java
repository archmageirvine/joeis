package irvine.oeis.a393;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a392.A392215;

/**
 * A393921 Number of ordered set partitions of [n] whose set of block sizes covers an initial interval.
 * @author Gregory Morse
 */
public class A393921 extends A392215 {

  @Override
  protected Z arrangements(final int size) {
    return Z.ONE;
  }

  @Override
  public Z next() {
    final Z[] row = nextRow();
    Z sum = Z.ZERO;
    for (int k = 0; k < row.length; ++k) {
      sum = sum.add(row[k].multiply(Functions.FACTORIAL.z(k)));
    }
    return sum;
  }
}
