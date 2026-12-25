package irvine.oeis.a203;

import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;
import irvine.oeis.triangle.PlaneTreeDegreeCounts;

/**
 * A203717 A Catalan triangle by rows.
 * @author Gregory Morse
 */
public class A203717 extends BaseTriangle {
  /** Construct the sequence. */
  public A203717() {
    super(1, 1, 1);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    return PlaneTreeDegreeCounts.exactly(n, k);
  }
}
