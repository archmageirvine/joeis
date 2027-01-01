package irvine.oeis.a093;

import irvine.math.z.Z;
import irvine.oeis.a001.A001263;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A093127 Triangle read by rows: differences of Narayana numbers.
 * @author Gregory Morse
 */
public class A093127 extends BaseTriangle {

  private final A001263 mNarayana = new A001263();

  /** Construct the sequence. */
  public A093127() {
    super(0, 0, 0, n -> n / 2 + 1);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    return k == 0 ? Z.ONE : mNarayana.a(n - k + 2, k + 1).subtract(mNarayana.a(n - k + 1, k));
  }
}
