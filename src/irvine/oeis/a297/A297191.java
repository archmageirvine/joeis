package irvine.oeis.a297;

import irvine.math.z.Z;
import irvine.oeis.a008.A008288;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A297191 Irregular triangle read by rows formed by taking every other row of the Delannoy array (A008288) regarded as a triangle.
 * @author Gregory Morse
 */
public class A297191 extends BaseTriangle {

  /** Construct the sequence. */
  public A297191() {
    super(0, 0, 0, n -> 2 * n + 1);
  }

  private final A008288 mDelannoy = new A008288();

  @Override
  public Z triangleElement(final int n, final int k) {
    return mDelannoy.get((long) k, 2L * n - k);
  }
}
