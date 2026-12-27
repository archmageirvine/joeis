package irvine.oeis.a153;

import irvine.math.z.Z;
import irvine.oeis.a144.A144150;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A153277 Array read by antidiagonals of higher order Bell numbers.
 * @author Gregory Morse
 */
public class A153277 extends UpperLeftTriangle {

  private final A144150 mBell = new A144150();

  /** Construct the sequence. */
  public A153277() {
    super(1, 1, 1, -1);
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    return mBell.matrixElement(n, k);
  }
}
