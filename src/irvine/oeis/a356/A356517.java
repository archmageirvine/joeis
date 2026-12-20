package irvine.oeis.a356;

import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A356517 Square array A(n, k), n &gt;= 2, k &gt;= 0, read by antidiagonals upwards; A(n, k) is the least integer with sum of digits k in base n.
 * @author Gregory Morse
 */
public class A356517 extends UpperLeftTriangle {

  /** Construct the sequence. */
  public A356517() {
    super(2, 2, 0, 1);
  }

  static Z least(final long base, final Z sum) {
    // Pack the largest digits into the least significant places.
    final Z[] qr = sum.divideAndRemainder(Z.valueOf(base - 1));
    return Z.valueOf(base).pow(qr[0].intValueExact()).multiply(qr[1].add(1)).subtract(1);
  }

  @Override
  public Z matrixElement(final int i, final int j) {
    return least(i, Z.valueOf(j));
  }
}
