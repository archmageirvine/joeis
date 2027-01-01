package irvine.oeis.a094;

import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A094568 Triangle of binary products of Fibonacci numbers.
 * @author Gregory Morse
 */
public class A094568 extends BaseTriangle {

  private final A094566 mProducts = new A094566();

  /** Construct the sequence. */
  public A094568() {
    super(1, 1, 1);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    return mProducts.a(n + 1, k <= n / 2 ? k : k + 1);
  }
}
