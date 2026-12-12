package irvine.oeis.a119;

import irvine.math.z.Z;
import irvine.oeis.a008.A008288;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A119800
 * @author Gregory Morse
 */
public class A119800 extends UpperLeftTriangle {

  private final A008288 mDelannoy = new A008288();

  /** Construct the sequence. */
  public A119800() {
    super(1, 1, 1, -1);
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    return mDelannoy.get((long) n, (long) k).add(mDelannoy.get((long) n, (long) k - 1));
  }
}
