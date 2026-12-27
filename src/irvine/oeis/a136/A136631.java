package irvine.oeis.a136;

import irvine.math.z.Z;
import irvine.oeis.triangle.TriangleAntidiagonalSumSequence;

/**
 * A136631 Antidiagonal sums of triangle A136630, omitting antidiagonals of all zeros.
 * @author Gregory Morse
 */
public class A136631 extends TriangleAntidiagonalSumSequence {

  /** Construct the sequence. */
  public A136631() {
    super(0, new A136630());
  }

  @Override
  public Z next() {
    Z sum;
    do {
      sum = super.next();
    } while (sum.isZero());
    return sum;
  }
}
