package irvine.oeis.a099;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A099897 XOR difference triangle, read by rows, of A099898 (in leftmost column) such that the main diagonal equals A099898 shift left and divided by 4.
 * @author Gregory Morse
 */
public class A099897 extends Triangle {

  private final int mShift;

  protected A099897(final int shift) {
    mShift = shift;
  }

  /** Construct the sequence. */
  public A099897() {
    this(2);
  }

  @Override
  protected Z compute(final int n, final int k) {
    if (n == 0) {
      return Z.ONE;
    }
    return k == 0 ? get(n - 1, n - 1).shiftLeft(mShift) : get(n, k - 1).xor(get(n - 1, k - 1));
  }
}
